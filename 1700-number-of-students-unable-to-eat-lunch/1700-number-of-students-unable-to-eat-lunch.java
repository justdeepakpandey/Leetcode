class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int one =0;
        int zero=0;
        for(int i=0;i<students.length;i++){
            if(students[i]==0){
                zero++;
            }
            if(students[i]==1){
                one++;
            }
        }
        for(int i=0;i<sandwiches.length;i++){
            if(sandwiches[i]==0){
                if(zero==0){
                    return sandwiches.length-i;
                }
                else{
                    zero--;
                }
            }
            if(sandwiches[i]==1){
                if(one==0){
                    return sandwiches.length-i;
                }
                else{
                   one--;
                }
            }
           
        }
         return 0;
    }
}