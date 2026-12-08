class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] bord = new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                bord[i][j] = '.';
            }
        }
        List<List<String>> ans = new ArrayList<>();
        ArrayList<String> str = new ArrayList<>();
      findNQueen(bord, 0, str, ans);
      return ans;  
    }
    public void findNQueen(char[][] bord, int i, List<String> str, List<List<String>> ans){
        if(i == bord.length){
            ans.add(new ArrayList<>(str));
            return;
        }

        for(int j=0; j<bord.length; j++){
            if(isSave(bord, i, j)){
                
                bord[i][j] = 'Q';
                str.add(new String(bord[i]));

                findNQueen(bord, i+1, str, ans);
                
                str.remove(str.size()-1);
                bord[i][j] = '.';   
            }
        }
    }
    public boolean isSave(char bord[][], int r, int c){

        //up
        for(int i=0; i<bord.length; i++){
            if(bord[i][c] == 'Q'){
                return false;
            }
        }

    //left daigonal
        for(int i=r, j=c; i>=0 && j>=0; i--, j--){
            if(bord[i][j] == 'Q'){
                return false;
            }
        }
        //right

        for(int i=r, j=c; i>=0 && j<bord.length; i--, j++){
            if(bord[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
}