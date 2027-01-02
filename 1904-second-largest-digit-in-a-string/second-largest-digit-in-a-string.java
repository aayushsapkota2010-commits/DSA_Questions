class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> digit=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int num=ch-'0';
                if(!digit.contains(num))
                {
                    digit.add(num);
                }
            }
        }

        Collections.sort(digit);

        if(digit.size()<2)
        {
            return -1;
        }

        return digit.get(digit.size()-2);
    }

        
        
    }
