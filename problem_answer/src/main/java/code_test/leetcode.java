package code_test;

public class leetcode {

    /**
     * "LX"替换一个"XL"，或者用一个"XR"替换一个"RX"
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(new leetcode().canTransform( "XXXXXLXXXX",
                                                        "LXXXXXXXXX"));
    }

    public boolean canTransform(String start, String end) {
        if(start.length()!=end.length()){
            return false;
        }
        return getAns(start,end)||getAns(end,start);
    }

    private boolean getAns(String end, String start) {
        for(int a=0;a<start.length();a++){
            char i = start.charAt(a);
            char j = end.charAt(a);
            if(i==j){
                continue;
            }
            if(a==start.length()-1){
                return false;
            }
            char jNext = end.charAt(a+1);
            char iNext = start.charAt(a+1);
            if(i=='L'){//XL
                if(iNext=='X'&&j=='X'&&jNext=='L'){
                    a++;
                }else{
                    return false;
                }
            }else if (i=='X'){//RX
                if(iNext=='R'&&j=='R'&&jNext=='X'){
                    a++;
                }else{
                    return false;
                }
            }else{
                return false;
            }
        }
        return true;
    }
}
