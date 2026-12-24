import gamerParadiseApiSlice from './gamerParadiseApiSlice'

export const mediaEndpoints = gamerParadiseApiSlice.injectEndpoints({
    tagTypes: ['account-details', 'order', 'products', 'franchises'],
    endpoints: builder => ({
        getFranchises: builder.query({
            query: () => ({
                url: `/franchises`,
                method: 'GET',
            }),
            providesTags: ['franchises'],
        }),
        getFranchiseById: builder.query({
            query: ({ franchiseId }) => ({
                url: `/franchise?franchiseId=${franchiseId}`,
                method: 'GET',
            }),
        }),
        getProducts: builder.query({
            query: ({ franchiseId }) => ({
                url: `/products?franchiseId=${franchiseId}`,
                method: 'GET',
            }),
            providesTags: ['products'],
        }),
        getProductById: builder.query({
            query: ({ productId }) => ({
                url: `/product?productId=${productId}`,
                method: 'GET',
            }),
        }),
        getPurchasedItems: builder.query({
            query: () => ({
                url: '/purchased-games',
                method: 'GET',
            }),
            providesTags: ['account-details'],
        }),
        getOrder: builder.query({
            query: () => ({
                url: '/order',
                method: 'GET',
            }),
            providesTags: ['order'],
        }),
        updateOrder: builder.mutation({
            query: ({ action, productId, quantity }) => ({
                url: '/update-order',
                method: 'POST',
                body: {
                    action,
                    productId,
                    quantity,
                },
            }),
            invalidateTags: ['order'],
        }),
        checkoutOrder: builder.mutation({
            query: () => ({
                url: '/checkout-order',
                method: 'POST',
            }),
            invalidateTags: ['account-details', 'order'],
        }),
        // Admin
        createFranchise: builder.mutation({
            query: ({ franchiseName, description }) => ({
                url: '/franchise/create',
                method: 'POST',
                body: {
                    franchiseName,
                    description
                },
            }),
            invalidateTags: ['franchises'],
        }),
        getProductPresignedUrls: builder.query({
            query: ({ fileNames, method }) => ({
                url: '/presigned-urls',
                method: 'POST',
                body: {
                    fileNames,
                    method,
                    type: 'GAME',
                },
            }),
        }),
        getInstaller: builder.query({
            query: () => ({
                url: '/installer',
                method: 'GET',
            }),
        }),
        createGame: builder.mutation({
            query: ({
                assets,
                description,
                franchiseId,
                price,
                productName,
                releaseState,
                releaseDate,
                thumbnail,
            }) => ({
                url: '/product/create',
                method: 'POST',
                body: {
                    assets,
                    description,
                    franchiseId,
                    price,
                    productName,
                    releaseState,
                    releaseDate,
                    thumbnail,
                    productType: 'GAME',
                },
            }),
            invalidateTags: ['products'],
        }),
        updateProduct: builder.mutation({
            query: ({ description, price, releaseState, releaseDate }) => ({
                url: '/product/update',
                method: 'POST',
                body: {
                    description,
                    price,
                    releaseState,
                    releaseDate,
                },
            }),
        }),
    }),
})

export const {
    useGetFranchisesQuery,
    useLazyGetFranchisesQuery,
    useGetFranchiseByIdQuery,
    useLazyGetFranchiseByIdQuery,
    useGetProductsQuery,
    useLazyGetProductsQuery,
    useGetProductByIdQuery,
    useLazyGetProductByIdQuery,
    useLazyGetProductPresignedUrlsQuery,
    useLazyGetInstallerQuery,

    useLazyGetPurchasedItemsQuery,
    useLazyGetOrderQuery,
    useUpdateOrderMutation,
    useCheckoutOrderMutation,
    useCreateFranchiseMutation,
    useCreateGameMutation,
    useUpdateProductMutation,
} = mediaEndpoints
