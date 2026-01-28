import java.util.Date;
public class Cinema {
	 
	 private char[][] aa = new char[ 2 ][ 5 ];
	 private char[][] ab = new char[ 2 ][ 5 ];
	 private char[][] ba = new char[ 4 ][ 4 ];
	 private char[][] bb = new char[ 4 ][ 4 ];
	 private double[][] prc = {{7, 7}, {10.5, 7}};
	 private boolean[][] thrd = {{false, false}, {true, false}}; 
	 private String[] movie = {"The Shawshank Redemption", "Pulp Fiction"};
	 private Date date;
	 
	
	 public  void setValues() {
		   for (int i=0; i<aa.length; i++) {
			   for (int j=0; j<aa[i].length; j++) {
				    aa[i][j] = 'A';
				    ab[i][j] = 'A';
			   }
		   }
		   for (int i=0; i<bb.length; i++) {
			   for (int j=0; j<bb[i].length; j++) {
				    bb[i][j] = 'A';
				    ba[i][j] = 'A';
			   }
		   }
		   
	 }
	 
	 
	 
	 public void reservation(int hall, int proj, int line, int seat) {
		 	this.date = new Date(); 
		 		if (hall == 1) {
		   			if (proj == 1) {
		   				aa[line-1][seat-1] = 'X';
		   			} else {
		   				ab[line-1][seat-1] = 'X';
		   			}
		   		}else {
		   			    
		   		    if (proj == 1) {
		   		    	ba[line-1][seat-1] = 'X';
		   		    } else {
		   		    	bb[line-1][seat-1] = 'X';
		   		    }
		   		}
		   		System.out.println("Ticket:  [id = " + hall +", 3D = " + thrd[hall-1][proj-1] +", movie = " + movie[hall-1] +", time = " + date +", price = " + prc[hall-1][proj-1] + "$]");
	 } 
	
public void showAvailability() {
	System.out.printf("Hall:  [id = 1, 3D = false, movie = The Shawshank Redemption, time = 19.00, price = 7$]\n");
	for (int i=0; i<aa.length; i++) {
		System.out.printf("Line %d", i+1);
		   for (int j=0; j<aa[i].length; j++) {
			    System.out.printf("   %c |", aa[i][j]);
			   
			   
	       }
		   System.out.println();
	}

System.out.printf("Hall:  [id = 1, 3D = false, movie = The Shawshank Redemption, time = 22.00 , price = 7$]\n");
for (int i=0; i<aa.length; i++) {
	System.out.printf("Line %d", i+1);
	   for (int j=0; j<aa[i].length; j++) {
		    System.out.printf("   %c |", ab[i][j]);
		   
		   
       }
	   System.out.println();
}

	 
System.out.printf("Hall:  [id = 2, 3D = true, movie = Pulp Fiction, time = 19.00, price = 10.5$]\n");
for (int i=0; i<ab.length; i++) {
	System.out.printf("Line %d", i+1);
	   for (int j=0; j<ba[i].length; j++) {
		    System.out.printf("   %c |", ba[i][j]);
		   
		   
       }
	   System.out.println();
}
	 
	 
System.out.printf("Hall:  [id = 2, 3D = false, movie = Pulp Fiction, time = 22.00 , price = 7$]\n");
for (int i=0; i<ab.length; i++) {
	System.out.printf("Line %d", i+1);
	   for (int j=0; j<ba[i].length; j++) {
		    System.out.printf("   %c |", bb[i][j]);
		   
		   
       }
	   System.out.println();
}
System.out.println();
}	 	 
	 		
}
