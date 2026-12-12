class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int rl = boxGrid.length;
        int cl = boxGrid[0].length;
        
        char[][] fin = new char[cl][rl];
        
        for(int i = 0;i<rl;i++){
            int left =0; int right=0;

                while (right < cl) {
                    if (boxGrid[i][right] == '*' ) {
                        left = right + 1;
                        right++;

                    }

                
                else if((boxGrid[i][left] == '#') && (boxGrid[i][right] == '.')){
                    boxGrid[i][left] = '.';
                    boxGrid[i][right] = '#';
                    left++;
                    right++;
                }
                else if (boxGrid[i][left] == '.' && left < right) {
                    left++;
                }

                else {
                    right++;
                }
                }
                
            }
        

            for(int i=0;i<rl;i++)
            {
                for(int j=0;j<cl;j++){
                    fin[j][rl-1-i]=boxGrid[i][j];
                }
            }

        
        return fin;
    }
}