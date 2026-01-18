public class Website {
    public static void main(String[] args) {
        String s="https://www.google.com";

        if(s.startsWith("https"))
        {
            System.out.println("hypertext website");
        }
        else if(s.startsWith("fttp"))
        {
            System.out.println("file transfer protocol");
        }
        if(s.endsWith(".com"))
        {
            System.out.println("public website");
        }
        else if(s.endsWith(".org"))
        {
            System.out.println("organisation website");
        }
        else if(s.endsWith(".gov"))
        {
            System.out.println("government website");
        }
    }
}
