class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        dis = []
        stack = []
        map = {}

        for i in range(len(speed)):
            diff = target - position[i]
            time = diff / speed[i]
            dis.append(diff)
            map[diff] = time

        dis.sort()

        for i in range(len(dis)):
            time = map.get(dis[i])

            if not stack:
                stack.append(time)
            elif time > stack[-1]:
                stack.append(time)

        return len(stack)