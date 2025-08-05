class shape
{
    void draw()
    {
        System.out.println("SHAPE");
    }    
}

class rectangle extends shape
{
    void draw()
    {
        System.out.println("RECTANGLE");
    }    
}
class test{
    public static void main(String[] args)
    {
        shape s = new rectangle();
        s.draw(); // Output: RECTANGLE
    }
}