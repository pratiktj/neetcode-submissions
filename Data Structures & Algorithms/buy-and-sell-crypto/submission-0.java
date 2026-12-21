class Solution {
    public int maxProfit(int[] prices) {
     int i=0,j=0,prevgain=0,currentgain=0;
                
     for(i=0;i<prices.length;i++)
     {   
        if(i==(prices.length)-1)
        {
           continue;
        }
         for(j=i+1;j<prices.length;j++)
         {
             if(prices[i]>prices[j])
             {
                continue;
             }
             else
             {
                currentgain=prices[j]-prices[i]; 
                if(currentgain>prevgain)
                {
                    prevgain=currentgain;
                }
             }

         }
        
        
     }

return prevgain;
}
}
