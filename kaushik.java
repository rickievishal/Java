class Library{
    List<Books> Boollist;
    List<Members> MemberList ;

    Library(){
        this.MemberList =  new ArrayList<>();
        this.Boollist =  new ArrayList<>();
    }
    public static void main(String [] args){
        
        Scanner scanner = new Scanner();
        int k=1;
        while (k==1){
            int j = scanner.nextInt();
            switch (j){
                case 1:
                    addbook();
                    break;
                case 2:
                    addMember();
                    break;
                case 3:
                    k=1;
                    break;
                case 4:
                    displayall();
                    break;
            }
        }
    }
    public void displayall(){
        System.out.println("Member List");
        for (Members k : MemberList){
            System.out.println(Name + isbcNumberbook);
        }
        System.out.println("Book List");
        for (Books k : Boollist){
            System.out.println(bookName + Author + Available + isbcNumber);
        }
    }
    public void addbook(){
        scanner.nextLine();
        Scanner scanner = new Scanner();
        System.out.println("Name of the Book");
        String bName = scanner.nextLine();
        System.out.println("Author");
        String Aut = scanner.nextLine();
        System.out.println("Available or not ");
        Boolean avai = scanner.nextBoolean();
        System.out.println("Unique Number");
        int num = scanner.nextInt();
        scanner.nextLine();
        Books obj = new Books( bName, Aut, avai, num);
        Boollist.add(obj);
    }
    public void addMember(){
        scanner.nextLine();
        Scanner scanner = new Scanner();
        System.out.println("Name of the Member");
        String MemberName = scanner.nextLine();
        System.out.println("Member Number");
        int isbcNumberMember = scanner.nextInt();
        scanner.nextLine();
        Members obj = new Members(MemberName ,isbcNumberMember);
        MemberList.add(obj);
    }
}
class Members{
        String Name ;
        int isbcNumber;
        List<Books> Memberborrow = new ArrayList<>();
        Members(String Mname,int MNum){
            this.Name = Mname;
            this.isbcNumber = MNum;
        }
        public void displaymem(){
            System.out.println(Name);
            System.out.println(isbcNumber);
            for (Books l : Memberborrow){
                System.out.println(l.bookName);
                System.out.println(l.isbcNumber);
                System.out.println(l.Available);
                System.out.println(l.Author);
            }
            
        }

}
class Borrow extends Library{
        Borrow(String Title,int isbc){
            Books obj1 = new Books();
            Library obj = new Library();
            for (Books k : Boollist){
                if (k.bookName == Title){
                    k.Available = false;
                    obj1=k ;
                }
            }
            for (Members m : MemberList){
                if (m.isbcNumber == isbc){
                    m.Memberborrow.add(obj1);
                }
            }
        }
}
class Books{
        String bookName;
        String Author;
        Boolean Available;
        int isbcNumberbook;
        Books(String bName,String Aut,Boolean avai,int num){
            this.bookName = bName;
            this.Author = Aut;
            this.Available = avai;
            this.isbcNumberbook = num;
        }
}
