class Solution {
    public boolean exist(char[][] board, String word) {
         boolean[][] visited = new boolean[board.length][board[0].length];

        for (int k = 0; k < board.length; k++) {
            for (int l = 0; l < board[0].length; l++) {

                if(check(board,new String(),word,k,l,visited)){
                    return true;
                }
            }
        }
        return false;
        
    }
    public  boolean check(char[][] board ,String currWord, String word, int i , int j,
    boolean[][] visited
                               ){
         if(currWord.length() == word.length()){
            if(currWord.equals(word)){
                return true;
            }
            return false;
        }

        if(i < 0 || j < 0 || i>= board.length || j >= board[0].length){
            return false;
        }
        if (board[i][j] != word.charAt(currWord.length())) {
            return false;
        }
        if(!visited[i][j]){
            visited[i][j] = true;
            boolean found =  check(board,currWord+board[i][j] , word,i-1,j,visited) ||
                    check(board,currWord+board[i][j] , word,i,j-1,visited)||
                    check(board,currWord+board[i][j] , word,i+1,j,visited)||
                    check(board,currWord+board[i][j] , word,i,j+1,visited);
            visited[i][j]=false;
            return found;
        }else{
            return false;
        }


        }
}
