package com.swftcoin.swap.api.vo;

import java.util.List;

/**
 * 分页实体类
 * 
 * @ClassName:Page
 * @Description:
 * @author: admin
 * @param <T>
 */
public class PageInfo<T> {
	/**
	 * 记录总数
	 */
	private long totalCount;
	/**
	 * 每页的记录数量
	 */
	private int pageSize;
	/**
	 * 当前页
	 */
	private int pageNo;
	/**
	 * 页总数
	 */
	private int totalPage;

	private T pageContent;



	public long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageNo() {
		return pageNo;
	}

	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	public T getPageContent() {
		return pageContent;
	}

	public void setPageContent(T pageContent) {
		this.pageContent = pageContent;
	}

	public void setTotalPage(int totalPage) {
		this.totalPage = totalPage;
	}

	public int getTotalPage() {
		return totalPage;
	}

	@Override
	public String toString() {
		return "PageInfo{" +
				"totalCount=" + totalCount +
				", pageSize=" + pageSize +
				", pageNo=" + pageNo +
				", totalPage=" + totalPage +
				", pageContent=" + pageContent +
				'}';
	}
}
