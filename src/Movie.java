public class Movie {
        String title;
        int rating;
        public Movie (String title, int rating){
            this.title=title;
            this.rating= rating;
        }
        public void displayRating(){
            if (rating>8){
                System.out.print("Excellent");
            }else if( rating<8 && rating >5){
                System.out.print("Good");
            }else{
                System.out.print("poor");

            }
        }
    }

