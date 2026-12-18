class Solution {
    public boolean isValidSudoku(char[][] board) {
        int iRow = 0, iCol = 0, i = 0, j = 0, k = 0, l = 0;
        int iTByT=9;

        boolean bRowValid=false,bColValid=false;
        for(iRow=0;iRow<9;iRow++)
        {
            for(i=0;i<9;i++)
            {
                for(j=i+1;j<9;j++)
                {
                    if(board[iRow][i] != '.' && board[iRow][i] == board[iRow][j])
                    {
                     bRowValid = false;
                     return bRowValid;  
                     
                    }

                    else
                    {
                        bRowValid=true;
                        
                    }
                    
                }
            }
        }

        if (bRowValid==true)
        {
            for(iCol=0;iCol<9;iCol++)
            {
               for(k=0;k<9;k++)
             {
                for(l=k+1;l<9;l++)
                {
                    if(board[k][iCol] != '.' && board[k][iCol] == board[l][iCol])
                    {
                     bColValid = false;
                     return bColValid;  
                     
                    }

                    else
                    {
                        bColValid=true;
                        
                    }
                    
                }
             }

            }
        }

                if(bColValid==true)
        {
            for(int box=0; box<iTByT; box++)
            {
                
                iRow = (box / 3) * 3;
                iCol = (box % 3) * 3;

                for(k=0; k<9; k++)
                {
                    for(l=k+1; l<9; l++)
                    {
                        if(board[iRow + k/3][iCol + k%3] != '.' && 
                           board[iRow + k/3][iCol + k%3] == board[iRow + l/3][iCol + l%3])
                        {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return false;

    }
}
