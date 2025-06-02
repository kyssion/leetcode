package leetcode;

import java.util.*;

public class code1152_用户网站访问行为分析 {
    public static void main(String[] args) {
        System.out.println(new code1152_用户网站访问行为分析(
        ).candy(
                new int[]{
                        3,2,1,2
                }
        ));
    }

    public int candy(int[] ratings) {
        int i = 1;
        int tryNum = 1;
        int ans= 0;
        while(i<ratings.length){
            if(ratings[i]>ratings[i-1]){
                ans = ans + tryNum;
                tryNum++;
                i++;
                continue;
            }
            if(ratings[i]==ratings[i-1]){
                ans = ans+tryNum;
                tryNum = 1;
                i++;
                continue;
            }
            int left = i-1;
            while(i<ratings.length && ratings[i]<ratings[i-1]){
                i++;
            }
            int right = i-1;
            ans = ans + (1+right-left)*(right-left)/2-1+Math.max(tryNum,right-left+1);
            tryNum=1;
        }
        return ans+tryNum;
    }
    class WebSiteStatus{
        String WebSite;
        int TimesTamp;
        public WebSiteStatus(String WebSite, int TimesTamp){
            this.WebSite = WebSite;
            this.TimesTamp = TimesTamp;
        }
    }
    public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {
        // 将用户的网站记录更新一下
        Map<String, List<WebSiteStatus>> map = new HashMap<String, List<WebSiteStatus>>();
        for(int i = 0; i < username.length; i++){
            if(!map.containsKey(username[i])){
                map.put(username[i],new ArrayList<>());
            }
            map.get(username[i]).add(new WebSiteStatus(website[i],timestamp[i]));
        }
        // 对每一个网站进行排序 。
        for(Map.Entry<String, List<WebSiteStatus>> entry : map.entrySet()){
            entry.getValue().sort(Comparator.comparingInt(o -> o.TimesTamp));
        }
        Map<String, Integer> siteCode = getStringIntegerMap(map);
        String maxKey = "";
        int maxValue = 0;
        for(Map.Entry<String, Integer> entry : siteCode.entrySet()){
            if(entry.getValue() == maxValue && maxKey.compareTo(entry.getKey())>0){
                maxKey=entry.getKey();
            }else if (entry.getValue() > maxValue){
                maxKey=entry.getKey();
                maxValue=entry.getValue();
            }
        }
        return Arrays.asList(maxKey.split("_"));
    }

    private static Map<String, Integer> getStringIntegerMap(Map<String, List<WebSiteStatus>> map) {
        Map<String,Integer> siteCode = new HashMap<>();
        for(Map.Entry<String, List<WebSiteStatus>> entry : map.entrySet()){
            Set<String> visited = new HashSet<>();
            for(int i=0;i<entry.getValue().size();i++){
                for(int j=i+1;j<entry.getValue().size();j++){
                    for(int k=j+1;k<entry.getValue().size();k++){
                        visited.add(entry.getValue().get(i).WebSite+"_"+entry.getValue().get(j).WebSite+"_"+entry.getValue().get(k).WebSite);
                    }
                }
            }
            for(String key : visited){
                siteCode.put(key,siteCode.getOrDefault(key,0)+1);
            }
        }
        return siteCode;
    }

}
