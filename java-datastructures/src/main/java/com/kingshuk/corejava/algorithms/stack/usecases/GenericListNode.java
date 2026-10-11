package com.kingshuk.corejava.algorithms.stack.usecases;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Builder
public class GenericListNode<T> {
    private T val;
    private GenericListNode<T> next;
}
