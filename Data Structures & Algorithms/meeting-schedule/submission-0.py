"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def canAttendMeetings(self, intervals: List[Interval]) -> bool:
        intervals.sort(key = lambda x:x.start)
        st=list()
        for i in range(len(intervals)):
            if len(st)==0:
                st.append(intervals[i])
            elif st[-1].end<=intervals[i].start:
                st.append(intervals[i])
        return len(st)==len(intervals)


