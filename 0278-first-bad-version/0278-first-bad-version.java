/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1;int r=n;
        while(l<=r){
            int m=l+(r-l)/2;
            boolean p=isBadVersion(m-1);
            boolean c=isBadVersion(m);
            boolean nx=isBadVersion(m+1); 
            if(c==true && p==false)
            return m;
            else if(c==true && p==true)
            r=m-1;
            else
            l=m+1;
        }

        return -1;
    }
}