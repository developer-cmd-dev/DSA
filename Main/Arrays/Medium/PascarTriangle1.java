package Arrays.Medium;

public class PascarTriangle1 {
    static void main() {
        int r=4,c=1;
        System.out.println(ncr(r-1,c-1));
    }

    public static int ncr (int r,int c){
        int result =1;

        for(int i=0;i<c;i++){
            result=result*(r-i);
            result= result/(i+1);
        }

        return result;
    }
}
