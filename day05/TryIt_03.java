void main() {
    String city1 = " Seoul ";
    String city2 = "seoul";

    IO.println(city1.equals(city2));
    IO.println(city1.trim().equalsIgnoreCase(city2));
    IO.println(city1.trim().toLowerCase().equals(city2));

}