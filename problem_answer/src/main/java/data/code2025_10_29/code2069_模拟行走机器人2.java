package data.code2025_10_29;

public class code2069_模拟行走机器人2 {
    class Robot {
        int width = 0;
        int height = 0;
        int stepNum;
        int all;
        boolean isFirst;
        public Robot(int width, int height) {
            this.width = width;
            this.height = height;
            this.all = 2*(width+height)-4;
            isFirst = true;
        }

        public void step(int num) {
            stepNum+=num;
            stepNum=stepNum%all;
            isFirst =false;
        }

        public int[] getPos() {
            int are = getAre();
            if(are==0){
                return new int[]{stepNum,0};
            }
            if(are==1){
                return new int[]{width-1,stepNum-width+1};
            }
            if(are==2){
                return new int[]{width-1-stepNum+width+height-2,height-1};
            }
            if(are==3){
                return new int[]{0,height-(stepNum-(2*width+height-3)+1)};
            }
            return new int[]{0,0};
        }

        private int getAre(){
            if(stepNum==0){
                return 0;
            }
            if(stepNum>0&&stepNum<width){
                return 0;
            }
            if(stepNum>=width&&stepNum<width+height-1){
                return 1;
            }
            if(stepNum>=width+height-1&&stepNum<2*width+height-2){
                return 2;
            }
            if(stepNum>=(2*width+height-2)&&stepNum<=all){
                return 3;
            }
            return -1;
        }

        public String getDir() {
            if(stepNum==0){
                if(isFirst){
                    return "East";
                }
                return "South";
            }
            int are = getAre();
            if(are==0){
                return "East";
            }
            if(are==1){
                return "North";
            }
            if(are==2){
                return "West";
            }
            if(are==3){
                return "South";
            }
            return "";
        }
    }

    public static void main(String[] args) {

    }
}
