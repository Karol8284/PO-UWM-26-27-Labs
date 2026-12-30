public class Company {
    protected String name;


    class Department{
        protected String name;

        public void printNames(){
            System.out.println("name: " + name);
        }
    }
    public void printName(){
        System.out.println("name: " +this.name);
        System.out.println(Company.this.name);
    }
}
