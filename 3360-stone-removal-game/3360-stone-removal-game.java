class Solution {
    public boolean canAliceWin(int n) {
        int remove=10;
        Boolean aliceturn = true;

        while(n>=remove){
            n = n-remove;

            remove--;
            aliceturn = !aliceturn;
        }

    return !aliceturn;  // tn(o)1    
    }
}