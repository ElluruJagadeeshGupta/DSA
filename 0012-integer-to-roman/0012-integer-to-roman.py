class Solution:
    def intToRoman(self, num: int) -> str:
        mohan=[1000,900,500,400,100,90,50,40,10,9,5,4,1]
        kish=["M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"]
        KK=""
        for i in range(len(mohan)):
            while num>=mohan[i]:
                KK+=kish[i]
                num-=mohan[i]
        return KK