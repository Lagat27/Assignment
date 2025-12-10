class Node:
    def __init__(self, data):
        self.data = data
        self.next = None


class LinkedList:
    def __init__(self):
        self.head = None

    #
    def insert(self, data):
        new = Node(data)
        if not self.head:
            self.head = new
            return
        temp = self.head
        while temp.next:
            temp = temp.next
        temp.next = new

    
    def delete(self, key):
        temp = self.head
        if temp and temp.data == key:
            self.head = temp.next
            return

        while temp and temp.next and temp.next.data != key:
            temp = temp.next

        if temp.next:
            temp.next = temp.next.next

    
    def traverse(self):
        temp = self.head
        while temp:
            print(temp.data)
            temp = temp.next



ll = LinkedList()
ll.insert(10)
ll.insert(20)
ll.insert(30)
ll.delete(20)
ll.traverse()
