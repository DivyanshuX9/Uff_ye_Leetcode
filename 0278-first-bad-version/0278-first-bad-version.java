/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0;
        int r=n;
        int mid=l+(r-l)/2;

        while(l<=r){
            mid=l+(r-l)/2;

            if(isBadVersion(mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
            if(isBadVersion(l) && l>0 && !isBadVersion(l-1)){
                return l;
            }
        }
        return 0;
    }
}