
package com.example.merchantapp.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.merchantapp.data.remote.api.ProductApi
import com.example.merchantapp.data.remote.dto.ProductDto
import kotlin.coroutines.cancellation.CancellationException

class ProductsPagingSource(
    private val api: ProductApi
) : PagingSource<Int, ProductDto>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, ProductDto> {

        return try {
            val skip = params.key ?: 0
            val limit = params.loadSize

            val response = api.getProducts(
                limit = limit,
                skip = skip
            )

            LoadResult.Page(
                data = response.products,
                prevKey = if (skip == 0) null else
                    (skip - limit).coerceAtLeast(0),
                nextKey = if (
                    skip + response.products.size < response.total
                ) {
                    skip + response.products.size
                } else {
                    null
                }
            )

        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, ProductDto>
    ): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.let { page ->
                page.prevKey?.plus(page.data.size)
                    ?: page.nextKey?.minus(page.data.size)
            }
        }
    }
}
