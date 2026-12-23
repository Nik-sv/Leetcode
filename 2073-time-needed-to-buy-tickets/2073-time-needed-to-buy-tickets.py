class Solution:
    def timeRequiredToBuy(self, tickets: list[int], k: int) -> int:
        
        queue = list(range(len(tickets)))
        time = 0

        while len(queue) > 0:

            person = queue.pop(0)

            tickets[person] -= 1
            time += 1

            if tickets[person] > 0:
                queue.append(person)
            
            if person == k and tickets[person] == 0:
                return time
