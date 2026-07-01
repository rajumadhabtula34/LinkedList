# UC3 – Append Nodes to Linked List

## Overview

This use case demonstrates how to append nodes to the end of a custom singly linked list. Unlike UC2, where nodes are added at the beginning of the list, UC3 appends each new node at the tail of the linked list.

## Objective

* Create a node with data **56**
* Append node **30** after **56**
* Append node **70** after **30**
* Produce the final linked list:

```text
56 -> 30 -> 70
```

## Features

* Append a node at the end of the linked list.
* Maintain both **head** and **tail** references.
* Traverse and display the linked list.

## Methods Implemented

* `append(INode newNode)` – Adds a node at the end of the linked list.
* `printList()` – Displays the linked list from head to tail.

## Expected Output

```text
56 -> 30 -> 70
```

## Learning Outcomes

* Understand tail insertion in a singly linked list.
* Learn how the `tail` reference helps perform efficient append operations.
* Differentiate between adding a node at the beginning (`add()`) and appending a node at the end (`append()`).

## Author

**Ram Raj**
