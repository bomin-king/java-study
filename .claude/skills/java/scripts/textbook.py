#!/usr/bin/env python3
"""교재 '자바 60일 완주'에서 필요한 부분만 글자로 꺼내 읽는 도구.

사용법:
  python3 textbook.py toc              60일 목차
  python3 textbook.py outline          날마다 배우는 개념 제목까지 담은 목차
  python3 textbook.py day 3            3일차 전체
  python3 textbook.py day 3 개념       3일차에서 제목에 '개념'이 들어간 부분만
  python3 textbook.py day git          준비 안내 '인텔리제이에서 깃 사용하기'
  python3 textbook.py day home         교재 첫 화면(공부하는 법, 막혔을 때)
  python3 textbook.py search equals    낱말이 나오는 날과 문장 찾기
  옵션 --refresh                       교재를 새로 내려받기

교재 페이지는 한 번 내려받아 캐시 폴더에 두고, 7일이 지나면 다시 받는다.
표준 라이브러리만 쓴다.
"""

import html
import os
import re
import subprocess
import sys
import tempfile
import time
import urllib.request
from html.parser import HTMLParser

URL = "https://ilovebambi.com/pages/java-60days.html"
CACHE_NAME = "java-60days.html"
MAX_AGE_SECONDS = 7 * 24 * 60 * 60
SEARCH_LIMIT = 40


# ---------------------------------------------------------------- 내려받기

def cache_path():
    """쓸 수 있는 캐시 폴더를 골라 파일 경로를 돌려준다."""
    candidates = [
        os.path.join(os.path.expanduser("~"), ".cache", "java-60days"),
        os.path.join(tempfile.gettempdir(), "java-60days"),
    ]
    for folder in candidates:
        try:
            os.makedirs(folder, exist_ok=True)
            if os.access(folder, os.W_OK):
                return os.path.join(folder, CACHE_NAME)
        except OSError:
            continue
    return os.path.join(tempfile.gettempdir(), CACHE_NAME)


def download(target):
    """교재 페이지를 target 에 저장한다. 실패하면 예외를 낸다."""
    partial = target + ".part"
    try:
        request = urllib.request.Request(URL, headers={"User-Agent": "Mozilla/5.0"})
        with urllib.request.urlopen(request, timeout=60) as response:
            data = response.read()
        with open(partial, "wb") as handle:
            handle.write(data)
    except Exception:
        # 파이썬의 인증서 설정 때문에 실패하는 맥이 있어 curl 로 한 번 더 시도한다.
        subprocess.run(
            ["curl", "-sSL", "--fail", "--max-time", "60", "-o", partial, URL],
            check=True,
        )
    if os.path.getsize(partial) < 100_000:
        os.remove(partial)
        raise RuntimeError("내려받은 파일이 너무 작습니다.")
    os.replace(partial, target)


def load_html(refresh=False):
    path = cache_path()
    exists = os.path.exists(path)
    stale = exists and (time.time() - os.path.getmtime(path) > MAX_AGE_SECONDS)
    if refresh or not exists or stale:
        try:
            download(path)
        except Exception as error:
            if not exists:
                sys.exit(
                    "교재를 내려받지 못했습니다: %s\n"
                    "인터넷 연결을 확인하거나, 이 도구 없이 references/curriculum.md 만 보고 답하세요."
                    % error
                )
            print("(새로 내려받지 못해 저장해 둔 교재를 씁니다)", file=sys.stderr)
    with open(path, encoding="utf-8", errors="replace") as handle:
        return handle.read()


# ---------------------------------------------------------------- 글자로 바꾸기

SECTION_RE = re.compile(
    r'<section class="page" id="([^"]+)"[^>]*>(.*?)</section>', re.S
)
SKIP_TAGS = {"svg", "script", "style", "button", "footer", "img"}
BLOCK_TAGS = {"p", "div", "figure", "ul", "ol", "table", "details", "header", "blockquote"}


class ToText(HTMLParser):
    """교재의 HTML 한 구역을 읽기 쉬운 글자로 바꾼다."""

    def __init__(self):
        super().__init__(convert_charrefs=True)
        self.out = []
        self.skip_depth = 0
        self.in_pre = False
        self.list_stack = []
        self.cell_open = False

    # 출력 도우미
    def emit(self, text):
        self.out.append(text)

    def newline(self, count=1):
        self.out.append("\n" * count)

    def handle_starttag(self, tag, attrs):
        if self.skip_depth:
            if tag in SKIP_TAGS:
                self.skip_depth += 1
            return
        if tag in SKIP_TAGS:
            if tag != "img":
                self.skip_depth = 1
            return
        classes = dict(attrs).get("class", "") or ""
        if tag == "h1":
            self.newline(2); self.emit("# ")
        elif tag == "h2":
            self.newline(2); self.emit("## ")
        elif tag == "h3":
            self.newline(2); self.emit("### ")
        elif tag == "h4":
            self.newline(2); self.emit("#### ")
        elif tag == "pre":
            self.newline(); self.emit("```\n"); self.in_pre = True
        elif tag == "code" and not self.in_pre:
            self.emit("`")
        elif tag == "li":
            self.newline()
            if self.list_stack and self.list_stack[-1] is not None:
                self.list_stack[-1] += 1
                self.emit("%d. " % self.list_stack[-1])
            else:
                self.emit("- ")
        elif tag == "ol":
            self.newline(); self.list_stack.append(0)
        elif tag == "ul":
            self.newline(); self.list_stack.append(None)
        elif tag == "tr":
            self.newline(); self.emit("| ")
        elif tag in ("td", "th"):
            self.cell_open = True
        elif tag == "figcaption":
            self.newline(); self.emit("[그림] ")
        elif tag == "summary":
            self.newline(2); self.emit("▶ ")
        elif tag == "br":
            self.newline()
        elif tag == "p" and "sub" in classes:
            self.newline(); self.emit("부제: ")
        elif tag == "div" and "callout-t" in classes:
            self.newline(2); self.emit("〔")
        elif tag == "div" and ("code-h" in classes or "prompt-h" in classes):
            self.newline(2); self.emit("〔")
        elif tag == "div" and "goal" in classes:
            self.newline()
        elif tag in BLOCK_TAGS:
            self.newline(2 if tag == "p" else 1)

    def handle_endtag(self, tag):
        if self.skip_depth:
            if tag in SKIP_TAGS:
                self.skip_depth -= 1
            return
        if tag == "pre":
            self.in_pre = False
            self.emit("\n```\n")
        elif tag == "code" and not self.in_pre:
            self.emit("`")
        elif tag in ("h1", "h2", "h3", "h4"):
            self.newline()
        elif tag in ("ol", "ul"):
            if self.list_stack:
                self.list_stack.pop()
            self.newline()
        elif tag in ("td", "th"):
            self.cell_open = False
            self.emit(" | ")
        elif tag in BLOCK_TAGS:
            self.newline()

    def handle_data(self, data):
        if self.skip_depth:
            return
        if self.in_pre:
            self.emit(data)
        else:
            self.emit(re.sub(r"\s+", " ", data))

    def text(self):
        raw = "".join(self.out)
        lines, fenced = [], False
        for line in raw.split("\n"):
            if line.strip() == "```":
                fenced = not fenced
                lines.append("```")
                continue
            lines.append(line.rstrip() if fenced else line.strip())
        result = "\n".join(lines)
        # 머리글 꼬리표 닫기: "〔 WeatherNow.java Java" -> "〔WeatherNow.java · Java〕"
        result = re.sub(
            r"〔 ?([^\n〕]*)",
            lambda m: "〔" + " · ".join(m.group(1).split("  ")).strip() + "〕",
            result,
        )
        result = re.sub(r"\n{3,}", "\n\n", result)
        return result.strip() + "\n"


def to_text(fragment):
    # 코드 머리글의 "파일 이름"과 "언어" 사이에 구분이 남도록 두 칸을 넣어 둔다.
    fragment = re.sub(r'</span><span class="code-l">', "</span>  <span class=\"code-l\">", fragment)
    # 머리말: "Day 3" 배지와 "1부 · 첫걸음"을 한 줄로, 목표에는 쌍점을 붙인다.
    fragment = re.sub(
        r'<span class="daybadge">(.*?)</span><span>(.*?)</span>',
        r"<p>[\1 · \2]</p>", fragment, flags=re.S)
    fragment = re.sub(r'<div class="goal"><b>(.*?)</b>', r'<div class="goal">\1: ', fragment, flags=re.S)
    parser = ToText()
    parser.feed(fragment)
    parser.close()
    return parser.text()


def sections(source):
    """(id, html) 목록. id 는 home, guide-git, day-1 … day-60."""
    return SECTION_RE.findall(source)


def strip_tags(fragment):
    return re.sub(r"\s+", " ", html.unescape(re.sub(r"<[^>]+>", "", fragment))).strip()


def meta(section_html):
    title = re.search(r"<h1>(.*?)</h1>", section_html, re.S)
    sub = re.search(r'<p class="sub">(.*?)</p>', section_html, re.S)
    part = re.search(r'<span class="daybadge">.*?</span><span>(.*?)</span>', section_html, re.S)
    goal = re.search(r'<div class="goal"><b>.*?</b>(.*?)</div>', section_html, re.S)
    return {
        "title": strip_tags(title.group(1)) if title else "",
        "sub": strip_tags(sub.group(1)) if sub else "",
        "part": strip_tags(part.group(1)) if part else "",
        "goal": strip_tags(goal.group(1)) if goal else "",
    }


def label(section_id):
    if section_id.startswith("day-"):
        return section_id[4:] + "일차"
    return {"home": "첫 화면", "guide-git": "준비 안내"}.get(section_id, section_id)


# ---------------------------------------------------------------- 명령

def cmd_toc(source):
    last_part = None
    for section_id, body in sections(source):
        if section_id == "home":
            continue
        info = meta(body)
        if info["part"] != last_part:
            last_part = info["part"]
            print("\n[%s]" % last_part)
        print("%s  %s — %s" % (label(section_id), info["title"], info["sub"]))


def concept_headings(section_html):
    """'개념 잡기' 아래의 작은 제목들. 없으면 그 날의 작은 제목 전부."""
    block = re.search(r"<h2>개념 잡기</h2>(.*?)(?=<h2>|$)", section_html, re.S)
    scope = block.group(1) if block else section_html
    return [strip_tags(h) for h in re.findall(r"<h3[^>]*>(.*?)</h3>", scope, re.S)]


def cmd_outline(source):
    last_part = None
    for section_id, body in sections(source):
        if section_id == "home":
            continue
        info = meta(body)
        if info["part"] != last_part:
            last_part = info["part"]
            print("\n## %s\n" % last_part)
        print("### %s · %s" % (label(section_id), info["title"]))
        if info["sub"]:
            print("- 다루는 것: %s" % info["sub"])
        if info["goal"]:
            print("- 목표: %s" % info["goal"])
        heads = concept_headings(body)
        if heads:
            print("- 개념: %s" % " / ".join(heads))
        print()


def find_section(source, key):
    key = key.lower().strip()
    wanted = {"git": "guide-git", "깃": "guide-git", "준비": "guide-git", "home": "home", "홈": "home"}.get(key)
    if wanted is None:
        digits = re.sub(r"\D", "", key)
        if not digits:
            sys.exit("몇 일차인지 숫자로 적어 주세요. 예: day 3")
        wanted = "day-%d" % int(digits)
    for section_id, body in sections(source):
        if section_id == wanted:
            return section_id, body
    sys.exit("교재에 %s 이(가) 없습니다. 1~60 사이 숫자나 git, home 을 쓰세요." % key)


def split_blocks(text, marker):
    """marker('## ' 또는 '### ')로 시작하는 줄을 기준으로 (제목, 본문) 묶음을 만든다."""
    blocks, current = [], None
    for line in text.split("\n"):
        if line.startswith(marker):
            current = [line[len(marker):], [line]]
            blocks.append(current)
        elif current is not None:
            if marker == "### " and line.startswith("## "):
                current = None
                continue
            current[1].append(line)
    return [(head, "\n".join(lines).strip()) for head, lines in blocks]


def cmd_day(source, key, words):
    section_id, body = find_section(source, key)
    text = to_text(body)
    if not words:
        print(text)
        return
    needle = " ".join(words).lower()
    header = text.split("\n## ", 1)[0].strip()

    # 문단마다 어느 제목 아래인지 적어 둔다.
    paragraphs = split_paragraphs(text)
    where, heading2, heading3 = [], "", ""
    for paragraph in paragraphs:
        if paragraph.startswith("## "):
            heading2, heading3 = paragraph[3:], ""
        elif paragraph.startswith("### "):
            heading3 = paragraph[4:]
        where.append(" › ".join(part for part in (heading2, heading3) if part))
    is_heading = [paragraph.startswith("#") for paragraph in paragraphs]
    mentions = [i for i, paragraph in enumerate(paragraphs)
                if not is_heading[i] and needle in paragraph.lower()]

    # 1) 제목에 낱말이 있으면 그 부분을 통째로 보여 주고, 같은 날 다른 곳도 알려 준다.
    for marker in ("## ", "### "):
        hits = [(head, block) for head, block in split_blocks(text, marker) if needle in head.lower()]
        if hits:
            print(header + "\n")
            print("\n\n".join(block for _, block in hits))
            shown = {head for head, _ in hits}
            others = []
            for i in mentions:
                parts = where[i].split(" › ") if where[i] else []
                if parts and not any(part in shown for part in parts) and where[i] not in others:
                    others.append(where[i])
            if others:
                print("\n같은 날 다른 곳에도 '%s' 이(가) 나옵니다. 필요하면 그 제목의 낱말로 다시 읽으세요:" % needle)
                for place in others:
                    print("  [%s]" % place)
            return

    # 2) 제목에 없으면 그 낱말이 든 문단과 앞뒤 문단을, 어느 제목 아래인지와 함께 보여 준다.
    picked = set()
    for i in mentions:
        for j in (i - 1, i, i + 1):
            if 0 <= j < len(paragraphs) and not is_heading[j] and where[j] == where[i]:
                picked.add(j)
    if not picked:
        print("%s 에는 '%s' 이(가) 나오지 않습니다. 제목 목록:" % (label(section_id), needle))
        for head, _ in split_blocks(text, "## "):
            print("  ## " + head)
        for head, _ in split_blocks(text, "### "):
            print("    ### " + head)
        return
    print(header)
    last_where = None
    for i in sorted(picked):
        if where[i] != last_where:
            last_where = where[i]
            print("\n[%s]" % (last_where or "머리말"))
        print("\n" + paragraphs[i])


def split_paragraphs(text):
    """빈 줄로 문단을 나누되, 코드 블록은 쪼개지 않고 꼬리표 줄은 뒤 문단과 묶는다."""
    paragraphs, current, fenced = [], [], False
    for line in text.split("\n"):
        if line.strip() == "```":
            fenced = not fenced
            current.append(line)
            continue
        if not fenced and not line.strip():
            if current:
                paragraphs.append("\n".join(current))
                current = []
            continue
        current.append(line)
    if current:
        paragraphs.append("\n".join(current))
    merged = []
    for paragraph in paragraphs:
        # 꼬리표 한 줄(코드 머리글, 참고·주의 상자의 제목)은 바로 뒤 문단과 묶는다.
        if merged and merged[-1].startswith("〔") and "\n" not in merged[-1] and not paragraph.startswith("#"):
            merged[-1] = merged[-1] + "\n" + paragraph
        else:
            merged.append(paragraph)
    return merged


def cmd_search(source, words):
    needle = " ".join(words).lower()
    if not needle:
        sys.exit("찾을 낱말을 적어 주세요. 예: search equals")
    per_day, shown = [], 0
    for section_id, body in sections(source):
        info = meta(body)
        text = to_text(body)
        heading2 = heading3 = ""
        hits = []
        for line in text.split("\n"):
            if line.startswith("## "):
                heading2, heading3 = line[3:], ""
            elif line.startswith("### "):
                heading3 = line[4:]
            if needle in line.lower():
                where = " › ".join(part for part in (heading2, heading3) if part)
                hits.append((where, line.strip()))
        if hits:
            per_day.append((section_id, info["title"], hits))
    if not per_day:
        print("교재에 '%s' 이(가) 나오지 않습니다." % needle)
        return
    print("'%s' 이(가) 나오는 곳 (나온 횟수):" % needle)
    print("  " + ", ".join("%s(%d)" % (label(sid), len(hits)) for sid, _, hits in per_day))
    print("처음 나오는 곳: %s 〈%s〉\n" % (label(per_day[0][0]), per_day[0][1]))
    for section_id, title, hits in per_day:
        for where, line in hits[:4]:
            if shown >= SEARCH_LIMIT:
                print("… 더 있습니다. 날짜를 정해 `day N %s` 로 읽으세요." % needle)
                return
            snippet = line if len(line) <= 160 else line[:157] + "…"
            print("%s 〈%s〉 %s\n    %s" % (label(section_id), title, ("› " + where) if where else "", snippet))
            shown += 1


def main(argv):
    args = [a for a in argv if a != "--refresh"]
    refresh = "--refresh" in argv
    if not args or args[0] in ("-h", "--help", "help"):
        print(__doc__)
        return
    command, rest = args[0], args[1:]
    if command not in ("toc", "outline", "day", "search"):
        sys.exit("모르는 명령입니다: %s\n\n%s" % (command, __doc__))
    source = load_html(refresh)
    if command == "toc":
        cmd_toc(source)
    elif command == "outline":
        cmd_outline(source)
    elif command == "day":
        if not rest:
            sys.exit("몇 일차인지 적어 주세요. 예: day 3")
        cmd_day(source, rest[0], rest[1:])
    else:
        cmd_search(source, rest)


if __name__ == "__main__":
    main(sys.argv[1:])
