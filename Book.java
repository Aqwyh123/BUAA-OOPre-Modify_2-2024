public class Book implements Cloneable {
    private final String name;
    private String magic;

    public Book(String name, String magic) {
        this.name = name;
        this.magic = magic;
    }

    public String getName() {
        return name;
    }

    @Override
    public Book clone() {
        try {
            return (Book) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public int getScore() {
        int begin = magic.indexOf("#");
        int end = magic.lastIndexOf("#");
        if (begin >= end) {
            return 0;
        }
        int qualification = 0;
        String[] segments = magic.substring(begin, end + 1).split("#");
        for (String segment : segments) {
            int numberOfLetters = 0;
            int numberOfDigits = 0;
            for (char c : segment.toCharArray()) {
                if (Character.isLetter(c)) {
                    ++numberOfLetters;
                } else if (Character.isDigit(c)) {
                    ++numberOfDigits;
                }
            }
            if (numberOfDigits != 0 && numberOfDigits >= numberOfLetters) {
                ++qualification;
            }
        }
        return qualification;
    }

    public void addMagic(String magic) {
        this.magic += magic;
    }

    public void subMagic(int a, int b) {
        if (a <= b) {
            if (a >= magic.length()) {
                magic = "";
            } else {
                magic = magic.substring(a, Integer.min(b + 1, magic.length()));
            }
        } else {
            magic = "";
        }
    }

    public boolean contains(String s) {
        return magic.contains(s);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Book book = (Book) obj;
        return name.equals(book.name) && magic.equals(book.magic);
    }
}
