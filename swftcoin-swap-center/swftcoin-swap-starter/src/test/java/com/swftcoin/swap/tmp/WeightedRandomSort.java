package com.swftcoin.swap.tmp;

import java.util.*;

public class WeightedRandomSort {

    public static void main(String[] args) {

        for (int i = 0; i < 5 ; i++) {
            List<Item> items = new ArrayList<>();

            // 添加一些带有不同权重的样本对象
            items.add(new Item("binance004", 5));
            items.add(new Item("huobi_pro004", 1));
            items.add(new Item("okex004sub001", 1));
            items.add(new Item("okex004sub002", 1));

            // 根据权重进行随机排序
            List<Item> sortedItems = weightedRandomSort(items);

            // 打印排序后的结果
            for (Item item : sortedItems) {
                System.out.println("第" + i + "次" + ": " +item.getName() + " - " + item.getWeight());
            }
        }

    }


    /**
     * 这个算法的核心思想是利用轮盘赌选择（Roulette Wheel Selection）算法，它是一种基于权重的随机选择机制，常用于遗传算法和进化计算中。轮盘赌选择算法根据每个项目（在这里是Item对象）的权重来赋予它们不同的选择概率。
     * 权重越高的项目被选中的概率越大。
     * 算法的核心步骤如下：
     * 计算总权重：首先，计算所有项目权重的总和。这个总和代表了轮盘赌选择中的“轮盘”大小。
     * 构建累计权重映射：然后，为每个项目计算其累计权重，即该项目及其之前所有项目的权重之和。这个映射用于快速确定随机数落在哪个项目的权重区间内。
     * 生成随机数：生成一个介于1和总权重之间的随机数。这个随机数代表了轮盘赌选择中的“指针”，它将决定哪个项目被选中。
     * 二分查找：使用二分查找算法在累计权重映射中快速找到随机数对应的项目。二分查找通过比较随机数与中间项目的累计权重来缩小搜索范围，直到找到包含随机数的权重区间。
     * 选择项目：找到包含随机数的权重区间后，选择该区间对应的项目作为本次选择的结果。
     * 重复选择：重复上述步骤，直到选择了所有项目。每次选择后，将选中的项目添加到结果列表中，并从原始列表中移除，以确保每个项目只被选择一次。
     * 返回结果：最终，返回包含所有按权重随机排序的项目的列表。
     * 这种算法的核心在于利用权重来影响随机选择的过程，使得权重高的项目具有更大的选择优势。虽然每次运行算法得到的结果可能是不同的，但权重高的项目被选中的频率会高于权重低的项目，从而实现了按权重随机排序的效果。
     */
    private static List<Item> weightedRandomSort(List<Item> items) {
        // 计算所有权重的总和
        int totalWeight = items.stream().mapToInt(Item::getWeight).sum();

        // 创建一个映射，将每个项目映射到它的累计权重
        Map<Item, Integer> cumulativeWeights = new HashMap<>();
        int currentCumulativeWeight = 0;
        for (Item item : items) {
            currentCumulativeWeight += item.getWeight();
            cumulativeWeights.put(item, currentCumulativeWeight);
        }

        // 用于存储排序结果的列表
        List<Item> sortedItems = new ArrayList<>();
        Random random = new Random();

        // 对于每个位置，根据轮盘赌选择算法选择一个项目
        for (int i = 0; i < items.size(); i++) {
            // 生成一个随机数
            int randomIndex = random.nextInt(totalWeight) + 1;

            // 使用二分查找找到随机数对应的项目
            int left = 0, right = items.size() - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (randomIndex <= cumulativeWeights.get(items.get(mid))) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // 将选中的项目添加到结果列表中
            sortedItems.add(items.get(left));
        }

        // 返回排序后的列表
        Set<Item> uniqueItems = new LinkedHashSet<>(sortedItems);
        List<Item> sortedUniqueItems = new ArrayList<>(uniqueItems);
        return sortedUniqueItems;
    }

}
