class ReportA {
    String title, author, format, colour;
    int pages;

    ReportA(String title) {
        this(title, "Unknown");
    }

    ReportA(String title, String author) {
        this(title, author, 1);
    }

    ReportA(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    ReportA(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Black");
    }

    ReportA(String title, String author, int pages, String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    public String toString() {
        return title + " | " + author + " | " + pages + " | " + format + " | " + colour;
    }
}

class ReportB {
    String title, author, format, colour;
    int pages;

    private ReportB(String title, String author, int pages, String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    static ReportB quick(String title) {
        return new ReportB(title, "Unknown", 1, "PDF", "Black");
    }

    static ReportB full(String title, String author, int pages) {
        return new ReportB(title, author, pages, "PDF", "Black");
    }

    public String toString() {
        return title + " | " + author + " | " + pages + " | " + format + " | " + colour;
    }
}

class ReportC {
    String title, author, format, colour;
    int pages;

    private ReportC(Builder b) {
        title = b.title;
        author = b.author;
        pages = b.pages;
        format = b.format;
        colour = b.colour;
    }

    static class Builder {
        String title, author = "Unknown", format = "PDF", colour = "Black";
        int pages = 1;

        Builder title(String t) {
            title = t;
            return this;
        }

        Builder author(String a) {
            author = a;
            return this;
        }

        Builder pages(int p) {
            pages = p;
            return this;
        }

        Builder format(String f) {
            format = f;
            return this;
        }

        Builder colour(String c) {
            colour = c;
            return this;
        }

        ReportC build() {
            return new ReportC(this);
        }
    }

    public String toString() {
        return title + " | " + author + " | " + pages + " | " + format + " | " + colour;
    }
}

public class Q10 {
    public static void main(String[] args) {
        System.out.println("Telescoping: " + new ReportA("Sales", "Ravi", 20));
        System.out.println("Factory:     " + ReportB.full("Sales", "Ravi", 20));
        System.out.println("Builder:     " + new ReportC.Builder().title("Sales").author("Ravi").pages(20).build());
        System.out.println("Quick factory: " + ReportB.quick("Draft"));
        System.out.println("Builder with colour: " + new ReportC.Builder().title("Art").colour("Blue").build());
        System.out.println("Choice for many optional fields: Builder");
    }
}
