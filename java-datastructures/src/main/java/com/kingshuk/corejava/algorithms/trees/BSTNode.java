package com.kingshuk.corejava.algorithms.trees;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
public class BSTNode {
    private BSTNode left;
    private BSTNode right;
    @ToString.Include
    private int data;

    public BSTNode(int data){
        this.data = data;
    }
}
