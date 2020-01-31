package leetcode.num1200_1250;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class K {
    public static void main(String args[]) {
        String computeExpr = "1 + 5 * 6 + 3*12/2 ";
        K test = new K();
        double result1 = test.computeWithVector(computeExpr);
        System.out.println(result1);
    }

    public double computeWithVector(String computeExpr) {
        StringTokenizer tokenizer = new StringTokenizer(computeExpr, "+-*/", true);
        List<Double> nums = new ArrayList<>();
        List<Operator> operators = new ArrayList<Operator>();
        Map<String, Operator> computeOper = this.getComputeOper();
        Operator curOper;
        String currentEle;
        while (tokenizer.hasMoreTokens()) {
            currentEle = tokenizer.nextToken().trim();
            if (!"".equals(currentEle)) {
                if (this.isNum(currentEle)) {
                    nums.add(Double.valueOf(currentEle));
                } else {
                    curOper = computeOper.get(currentEle);
                    if (curOper != null) {
                        while (!operators.isEmpty()
                                && operators.get(operators.size()-1).priority() >= curOper
                                .priority()) {
                            compute(nums, operators);
                        }
                        operators.add(curOper);
                    }
                }
            }
        }
        while (!operators.isEmpty()) {
            compute(nums, operators);
        }
        return nums.get(0);
    }

    private boolean isNum(String str) {
        String numRegex = "^\\d+(\\.\\d+)?$";
        return Pattern.matches(numRegex, str);
    }

    private Map<String, Operator> getComputeOper() {
        return new HashMap<String, Operator>() {
            private static final long serialVersionUID = 7706718608122369958L;
            {
                put("+", Operator.PLUS);
                put("-", Operator.MINUS);
                put("*", Operator.MULTIPLY);
                put("/", Operator.DIVIDE);
            }
        };
    }

    private void compute(List<Double> nums, List<Operator> operators) {
        Double num2 = nums.remove(nums.size() - 1);
        Double num1 = nums.remove(nums.size() - 1);
        Double computeResult = operators.remove(operators.size() - 1).compute(
                num1, num2);
        nums.add(computeResult);
    }
    private enum Operator {
        //
        PLUS {
            @Override
            public int priority() {
                return 1;
            }

            @Override
            public double compute(double num1, double num2) {
                return num1 + num2;
            }
        },
        MINUS {
            @Override
            public int priority() {
                return 1;
            }

            @Override
            public double compute(double num1, double num2) {
                return num1 - num2;
            }
        },
        MULTIPLY {
            @Override
            public int priority() {
                return 2;
            }

            @Override
            public double compute(double num1, double num2) {
                return num1 * num2;
            }
        },
        DIVIDE {
            @Override
            public int priority() {
                return 2;
            }

            @Override
            public double compute(double num1, double num2) {
                return num1 / num2;
            }
        };
        public abstract int priority();

        public abstract double compute(double num1, double num2);
    }
}