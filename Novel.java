public class Novel {
    private int isbn;
    private String title, author, genre;
    private double price;

    public Novel(String t, String au, String g, int i, double p){
        isbn = i;
        title = t;
        author = au;
        genre = g;
        price = p;
    }

    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getGenre(){
        return genre;
    }
    public int getIsbn(){
        return isbn;
    }
    public double getPrice(){
        return price;
    }

    public void setTitle (String t, String au, String g){
        title = t;
        author = au;
        genre = g;
    }
    public void setIsbn (int i){
        isbn = i;
    }
    public void setPrice(double  p){
        price = p;
    }

    public void display (){
        System.out.println("================");
        System.out.println("Tittle : "+title);
        System.out.println("Author : "+author);
        System.out.println("Genre : "+genre);
        System.out.println("ISBN : "+isbn);
        System.out.println("Price : "+price);
        System.out.println("================");
    }
}
