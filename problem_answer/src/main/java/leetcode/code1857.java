
package leetcode;

import java.util.*;

public class code1857 {
    public static void main(String[] args) {
        System.out.println(
                new Main().snakesAndLadders(
                        new int[][] {{-1,-1,-1,-1,-1,-1},{-1,-1,-1,-1,-1,-1},{-1,-1,-1,-1,-1,-1},{-1,35,-1,-1,13,-1},{-1,-1,-1,-1,-1,-1},{-1,15,-1,-1,-1,-1}}
                )
        );
    }

    public int snakesAndLadders(int[][] board) {
        int length = board.length*board.length;
        int[] dp = new int[length];
        int[] goToIndex = rebuildIndexMap(board);
        return dfsFind(goToIndex,dp, 0,length);
    }

    private int[] rebuildIndexMap(int[][] board) {
        int n = board.length;
        boolean start = true;
        int[] ans = new int[n*n];
        int index = 0;
        for (int i=n-1;i>=0;i--){
            if (start){
                for (int j=0;j<n;j++){
                    ans[index++] = board[i][j]-1;
                }
            }else{
                for(int j=n-1;j>=0;j--){
                    ans[index++] = board[i][j]-1;
                }
            }
            start = !start;
        }
        return ans;
    }

    private int dfsFind(int[] board, int[] dp, int x, int length) {
        Set<Integer> visited = new HashSet<>();
        Arrays.fill(dp, Integer.MAX_VALUE);
        visited.add(x);
        int time = 0;
        while(!visited.isEmpty()){
            Set<Integer> nextVisited = new HashSet<>();
            for(int i : visited){
                if(dp[i]!=Integer.MAX_VALUE){
                    continue;
                }
                dp[i] = time;
                if(i==length-1){
                    return dp[i];
                }
                for(int k=1;k<=6&&i+k<length;k++){
                    if(board[i+k]!=-2){
                        if(dp[board[i+k]]==Integer.MAX_VALUE){
                            nextVisited.add(board[i+k]);
                        }
                    }else{
                        if(dp[i+k]==Integer.MAX_VALUE){
                            nextVisited.add(i+k);
                        }
                    }
                }
                visited =nextVisited;
            }
            time++;
        }
        return -1;
    }

    // 2359. 找到离给定两个节点最近的节点
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int[][] step = new int[edges.length][2];
        int time = 1;
        while(node1!=-1 &&step[node1][0]==0 && node2!=-1&&step[node2][1]==0) {
            step[node1][0] = time;
            step[node2][1] = time;
            if(step[node1][1]!=0&&step[node2][0]!=0){
                return Math.min(node1,node2);
            }else if(step[node2][0]!=0){
                return node2;
            }else if(step[node1][1]!=0){
                return node1;
            }
            node1=edges[node1];
            node2=edges[node2];
            time++;
        }
        while(node1!=-1&&step[node1][0]==0) {
            if(step[node1][1]!=0){
                return node1;
            }
            step[node1][0] = time++;
            node1=edges[node1];
        }
        while(node2!=-1&&step[node2][1]==0) {
            if(step[node2][0]!=0){
                return node2;
            }
            step[node2][1] = time++;
            node2=edges[node2];
        }
        return -1;
    }

    // code3373 todo 这种染色的问题其实还是可以优化的 其实已经发现了 再想想就能的的一个结论 ， 在一个染色的系统中 ， 白色=总结点的-黑色 。 如果知道了当前白色节点的值  当前黑色节点的之就是总量-白色 。 红黑树
    // todo 其实这道题的底层思维和之前的都是类似的 ，  将问题转化 - 看一下全局
    // code3373。 连接两棵树后最大目标节点数目 II
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        // 1. 深度搜索确定0号节点的各个维度的奇数和偶数的次数 0 偶数 1 奇数
        int[][] m = getDataInfo(edges1);
        int[][] n = getDataInfo(edges2);
        int maxO = 0;
        int maxJ = 0;
        for(int[] i : n){
            maxJ = Math.max(i[1],maxJ);
            maxO = Math.max(i[0],maxO);
        }
        int addStep = Math.max(maxJ,maxO);
        int[] ans = new int[edges1.length+1];
        for(int i = 0; i < edges1.length+1; i++){
            ans[i] = m[i][0]+addStep;
        }
        return ans;
    }

    private int[][] getDataInfo(int[][] edges1) {
        List<List<Integer>> nodeMap= new ArrayList<>();
        for(int i = 0; i < edges1.length+1; i++){
            nodeMap.add(new ArrayList<>());
        }
        for (int[] ints : edges1) {
            nodeMap.get(ints[0]).add(ints[1]);
            nodeMap.get(ints[1]).add(ints[0]);
        }
        // 获得了从0开始的节点之
        int[][] ans = new int[nodeMap.size()][2];
        dfsV2(ans,nodeMap,0,new boolean[edges1.length+1]);
        // 处理整个树.
        dfsV3(ans,nodeMap,0,0,new boolean[edges1.length+1]);
        return ans;
    }

    private void dfsV3(int[][] ans, List<List<Integer>> nodeMap, int index, int parent, boolean[] used) {
        used[index] = true;
        List<Integer> children = nodeMap.get(index);
        // 非0节点要更新这个节点的数值
        if(index !=0){
            // 1. parent 节点扔掉当前节点值
            int o = ans[parent][0]-ans[index][1];
            int j = ans[parent][1]-ans[index][0];
            ans[index][0] = ans[index][0]+j;
            ans[index][1] = ans[index][1]+o;
        }
        for(Integer child : children){
            if(!used[child]){
                dfsV3(ans,nodeMap,child,index, used);
            }
        }
    }

    private void dfsV2(int[][] ans, List<List<Integer>> nodeMap, int index, boolean[] used) {
        used[index] = true;
        List<Integer> children=nodeMap.get(index);
        ans[index][0]++;// 当前节点一定是偶节点
        if(children.isEmpty()){
            return;
        }
        for(Integer child : children){
            if(!used[child]){
                dfsV2(ans,nodeMap,child, used);
                ans[index][0]+=ans[child][1];
                ans[index][1]+=ans[child][0];
            }
        }
    }


    // code 3372. 连接两棵树后最大目标节点数目 I
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        if(k==0){
            int[] res = new int[edges1.length+1];
            Arrays.fill(res,1);
            return res;
        }
        int[] m = getMessage(edges1,k);
        int[] n = getMessage(edges2,k-1);
        int max= 0;
        for(int i : n){
            max=Math.max(max,i);
        }
        for(int i=0;i<m.length;i++){
            m[i]+=max;
        }
        return m;
    }

    private int[] getMessage(int[][] edges1, int k) {
        Map<Integer,List<Integer>> map = new HashMap<>();
        int length = edges1.length;
        for (int[] ints : edges1) {
            if (!map.containsKey(ints[0])) {
                map.put(ints[0], new ArrayList<>());
            }
            if(!map.containsKey(ints[1])){
                map.put(ints[1], new ArrayList<>());
            }
            map.get(ints[0]).add(ints[1]);
            map.get(ints[1]).add(ints[0]);
        }
        int[] res =  new int[length+1];
        for(int i=0;i<=length;i++){
            boolean[] visited = new boolean[length+1];
            res[i]=dfs(i,map,k,visited);
        }
        return res;
    }

    private int dfs(int i, Map<Integer, List<Integer>> map, int k, boolean[] visited) {
        visited[i]=true;
        int ans=1;
        List<Integer> child = map.get(i);
        if(child==null|| child.isEmpty()||k==0){
            return 1;
        }
        for(int j:child){
            if(visited[j]){
                continue;
            }
            ans += dfs(j,map,k-1, visited);
        }
        return ans;
    }

    // code1857 拓扑排序
    public int largestPathValue(String colors, int[][] edges) {
        Queue<Integer> zeroNode = new LinkedList<>();
        int[] nodeR = new int[colors.length()];
        Map<Integer, List<Integer>> mapGoto = new HashMap<>();
        for (int[] edge : edges) {
            nodeR[edge[1]]++;
            if (!mapGoto.containsKey(edge[0])) {
                mapGoto.put(edge[0], new ArrayList<>());
            }
            mapGoto.get(edge[0]).add(edge[1]);
        }
        int[][] dp = new int[colors.length()][26];
        for (int a=0;a<colors.length();a++) {
            if(nodeR[a]==0){
                zeroNode.add(a);
                dp[a][colors.charAt(a)-'a']++;
            }
        }
        int ans = -1;
        int deleteNun = 0;
        while(!zeroNode.isEmpty()){
            int node =  zeroNode.poll();
            deleteNun++;
            List<Integer> childrenList = mapGoto.getOrDefault(node,new ArrayList<>());
            for(int i=0;i<childrenList.size();i++){
                nodeR[childrenList.get(i)]--;
                if(nodeR[childrenList.get(i)]==0){
                    zeroNode.add(childrenList.get(i));
                }
                for(int a=0;a<26;a++){
                    dp[childrenList.get(i)][a]=Math.max(dp[node][a]+(a==colors.charAt(childrenList.get(i))-'a'?1:0),dp[childrenList.get(i)][a]);
                    ans = Math.max(ans,dp[childrenList.get(i)][a]);
                }
            }
        }
        if(deleteNun!=colors.length()){
            return -1;
        }
        return ans;
    }

}