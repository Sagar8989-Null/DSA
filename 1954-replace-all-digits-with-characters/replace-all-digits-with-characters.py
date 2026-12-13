class Solution(object):
    def replaceDigits(self, s):
        """
        :type s: str
        :rtype: str
        """

        s = list(s)

        for i in range(1,len(s),2):
            no = ord(s[i-1]) + int(s[i])
            s[i] = chr(no)
             
        return ''.join(s)