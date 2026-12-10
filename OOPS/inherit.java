public class inherit {

    static class Product {
        private String lang;
        private String tech;

        public Product(String lang, String tech) {
            this.lang = lang;
            this.tech = tech;
        }

        public String getLang() {
            return lang;
        }

        public String getTech() {
            return tech;
        }
    }

    static class Book extends Product {
        private String name;

        public Book(String lang, String tech, String name) {
            super(lang, tech); // calling parent constructor
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {

        Book b = new Book("Java", "Spring Boot", "Java Mastery");

        System.out.println("Language: " + b.getLang());
        System.out.println("Technology: " + b.getTech());
        System.out.println("Book Name: " + b.getName());
    }
}