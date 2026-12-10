/*
Given the head of a sorted linked list, delete all duplicates such that each element appears only once. 
Return the linked list sorted as well.
 */

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

// Converts an array into a Linked List
fun createLinkedList(values: IntArray): ListNode? {
    if (values.isEmpty()) return null

    val head = ListNode(values[0])
    var current = head

    for (i in 1 until values.size) {
        current.next = ListNode(values[i])
        current = current.next!!
    }

    return head
}

// Prints the Linked List
fun printLinkedList(head: ListNode?) {
    var current = head

    while (current != null) {
        print("${current.`val`} -> ")
        current = current.next
    }

    println("null")
}

fun main() {
    val head = createLinkedList(intArrayOf(1, 1, 2, 3, 3))

    printLinkedList(head)

    // Write your duplicate-removal logic here
    var pointer = head

        while (pointer?.next != null) {

            if (pointer.`val` == pointer.next!!.`val`) {
                pointer.next = pointer.next!!.next
            } else {
                pointer = pointer.next
            }
        }

        printLinkedList(head)
    
}