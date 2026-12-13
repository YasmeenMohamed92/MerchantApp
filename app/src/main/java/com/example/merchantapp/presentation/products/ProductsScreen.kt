
package com.example.merchantapp.presentation.products

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.merchantapp.presentation.products.components.ProductItem
import androidx.compose.ui.res.stringResource
import com.example.merchantapp.R

@Composable
fun ProductsScreen(
    onBackClick: () -> Unit,
    viewModel: ProductsViewModel = hiltViewModel()
) {

    val lazyProducts =
        viewModel.products.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            // Header
            ProductsHeader(
                onBackClick = onBackClick,
                onRefreshClick = {
                    lazyProducts.refresh()
                }
            )

            // Products Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 24.dp)
            ) {

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = stringResource(R.string.products_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = stringResource(R.string.products_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                ProductsContent(
                    lazyProducts = lazyProducts,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}


@Composable
private fun ProductsHeader(
    onBackClick: () -> Unit,
    onRefreshClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier.size(40.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back"
            )
        }

        Text(
            text = stringResource(R.string.products_title),
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold
        )

        IconButton(
            onClick = onRefreshClick,
            modifier = Modifier.size(40.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = stringResource(R.string.product_refresh)
            )
        }
    }
}


@Composable
private fun ProductsContent(
    lazyProducts: androidx.paging.compose.LazyPagingItems<
            com.example.merchantapp.domain.model.Product
            >,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        when {

            // Initial Loading
            lazyProducts.loadState.refresh is LoadState.Loading &&
                    lazyProducts.itemCount == 0 -> {

                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            // Initial Error
            lazyProducts.loadState.refresh is LoadState.Error &&
                    lazyProducts.itemCount == 0 -> {

                val error =
                    lazyProducts.loadState.refresh as LoadState.Error

                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = error.error.localizedMessage
                            ?: stringResource(R.string.something_went_wrong)
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Button(
                        onClick = {
                            lazyProducts.retry()
                        }
                    ) {
                        Text(stringResource(R.string.retry))
                    }
                }
            }

            // Empty State
            lazyProducts.loadState.refresh is LoadState.NotLoading &&
                    lazyProducts.itemCount == 0 -> {

                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = stringResource(R.string.no_products_available),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Button(
                        onClick = {
                            lazyProducts.refresh()
                        }
                    ) {
                        Text("Refresh")
                    }
                }
            }

            // Products List
            else -> {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(
                        count = lazyProducts.itemCount,
                        key = lazyProducts.itemKey { product ->
                            product.id
                        }
                    ) { index ->

                        lazyProducts[index]?.let { product ->

                            ProductItem(
                                product = product
                            )
                        }
                    }

                    // Bottom Loading / Error
                    item {

                        when (lazyProducts.loadState.append) {

                            is LoadState.Loading -> {

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator()
                                }
                            }

                            is LoadState.Error -> {

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = stringResource(R.string.unable_to_load_more_products)
                                    )

                                    Spacer(
                                        modifier = Modifier.height(8.dp)
                                    )

                                    Button(
                                        onClick = {
                                            lazyProducts.retry()
                                        }
                                    ) {
                                        Text(stringResource(R.string.retry))
                                    }
                                }
                            }

                            else -> Unit
                        }
                    }
                }
            }
        }
    }
}
