package com.example.front_backEnd;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.lang.Math;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class CalcController {
    @GetMapping("/calc/add/{a}/{b}")

    public String Add(@PathVariable int a, @PathVariable int b){
        int sum=a+b;
        return "Addition: "+sum;
    }


    @GetMapping("calc/log2/{num}")
    public String Log2(@PathVariable double num){
        return "Log of "+num+" to the base 2: "+Math.log(num);
    }

    @GetMapping("calc/log10/{num}")
    public String Log10(@PathVariable double num){
        return "Log of "+num+" to the base 10: "+Math.round(Math.log(num));
    }

    @GetMapping("calc/sin/{angle}")
    public String sin(@PathVariable double angle){
//        return "Sin of "+angle+" is: "+(Math.sin(angle);
        return String.format("Sin of %f is: %.2f",angle,Math.sin(angle));

    }

    @GetMapping("calc/cos/{angle}")
    public String cos(@PathVariable double angle){
//        return "Cos of "+angle+" is: "+Math.cos(angle);
        return String.format("Cos of %f is: %.2f",angle,Math.cos(angle));

    }

    @GetMapping("calc/tan/{angle}")
    public String tan(@PathVariable double angle){
//        return "Tan of "+angle+" is: "+Math.tan(angle);
        return String.format("Tan of %f is: %.2f",angle,Math.tan(angle));
    }

}



@RestController
class ReturnExample{
    @GetMapping("/calc/add1/{a}/{b}")
    public Map<String,Object> add(@PathVariable int a, @PathVariable int b){
        return Map.of("operation","addition","result",a+b);
    }

    @GetMapping("/cal/spiral")
    public List<Integer> spiralMat(){
        List<Integer> ans=new ArrayList<>();
        int[][] mat={{1,2,3},{4,5,6},{7,8,9}};


        int left=0;
        int top=0;
        int right=mat[0].length-1;
        int bottom=mat.length-1;

        while(top<=bottom && left<=right) {
            for(int i=left; i<=right; i++) {
                ans.add(mat[top][i]);
            }
            top++;

            for(int i=top; i<=bottom; i++) {
                ans.add(mat[i][right]);

            }
            right--;

            if(top<=bottom) {
                for(int i=right; i>=left; i--) {
                    ans.add(mat[bottom][i]);
                }
                bottom--;
            }

            if(left<=right) {
                for(int i=bottom; i>=top; i--) {
                    ans.add(mat[i][left]);
                }
                left++;
            }

        }
        return ans;

    }


}
