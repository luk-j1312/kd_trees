# 2D Geometric Search

## Overview
This project implements a 2D symbol table supporting efficient **range search** and **nearest-neighbor search** over planar point data.

Given a set of points with associated values, the system supports:
- **Range search**: return all points inside an axis-aligned query rectangle  
- **Nearest-neighbor search**: return the point closest to a query location  

These operations are foundational in spatial databases, geographic search, physics simulation, and machine learning.

## Approach
Two implementations were developed and compared:

- **Brute-force search** using a Red-Black BST for point storage  
- **2D-tree (k-d tree)** for asymptotically faster spatial queries  

The brute-force implementation provides straightforward correctness, while the 2D-tree enables efficient pruning during search.

## Implementation Details
The 2D-tree recursively partitions the plane using alternating vertical and horizontal splits, storing each point within an associated bounding rectangle.

Performance improvements come from geometric pruning:

- **Range search** ignores subtrees whose bounding rectangles do not intersect the query rectangle  
- **Nearest-neighbor search** prunes subtrees whose bounding rectangles are farther than the current best candidate  

This reduces unnecessary traversal and significantly improves query performance on large datasets.

## Concepts Used
- k-d trees (2D spatial partitioning)  
- Red-Black BSTs  
- Recursive search and pruning  
- Computational geometry  
- Spatial indexing and query optimization  

## Purpose
This assignment demonstrates how geometric data structures enable scalable spatial search by reducing high-dimensional search complexity through recursive partitioning and pruning.