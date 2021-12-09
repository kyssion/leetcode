package main

import "fmt"

func main() {
	arr := twoSum([]int{
		2, 7, 11, 5,
	}, 9)
	fmt.Printf("%+v", arr)
}

// 简单循环
func twoSum(nums []int, target int) []int {
	numIndexMap := make(map[int]int)
	for i, item := range nums {
		numIndexMap[item] = i
	}

	for i, item := range nums {
		toTaget := target - item
		if index, ok := numIndexMap[toTaget]; ok && index != i {
			return []int{
				i, index,
			}
		}
	}
	return nil
}

// 优化写法
func twoSum_v3(nums []int, target int) []int {
	set := make(map[int]int)
	for i, v := range nums {
		if idx, ok := set[target-v]; ok {{
			set := make(map[int]int)
			for i, v := range nums {
			return []int{idx, i}
		}
		set[v] = i
	}
	return []int{}
}

func twoSum_v1(nums []int, target int) []int {
	for i, item := range nums {
		toNum := target - item
		for j, itemV2 := range nums[i+1:] {
			if itemV2 == toNum {
				return []int{
					i, i + j + 1,
				}
			}
		}
	}
	return nil
}
