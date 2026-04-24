package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int mukashiweight =10;//一年前の体重
        int imaweight=30;//現在の体重
        int result=imaweight-mukashiweight;
        System.out.println(result);

        // 問2
        int total=50;//すべて
        int people=3;//人数
        int per=10;//配る枚数
        int remain=total-(people * per);
        System.out.println(remain);//あまり

        // 問3
        String[] words={"book","pen","car","computer"};
        int max=words[0].length();
        int min=words[0].length();
        for(int i = 0; i < words.length;i++){
            int x= words[i].length();
            if(x > max ){ max = x ; }
            if(x < min ){ min = x ; }
        }
        int outcome= max - min;
        System.out.println(outcome);

    }
}
