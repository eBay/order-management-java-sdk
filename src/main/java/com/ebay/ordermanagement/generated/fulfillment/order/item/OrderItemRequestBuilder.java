// Copyright 2026 eBay Inc.
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.ebay.ordermanagement.generated.fulfillment.order.item;

import com.ebay.ordermanagement.generated.fulfillment.models.ErrorResponse;
import com.ebay.ordermanagement.generated.fulfillment.models.Order;
import com.ebay.ordermanagement.generated.fulfillment.order.item.issue_refund.IssueRefundRequestBuilder;
import com.ebay.ordermanagement.generated.fulfillment.order.item.shipping_fulfillment.ShippingFulfillmentRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /order/{order-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrderItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The issue_refund property
     * @return a {@link IssueRefundRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IssueRefundRequestBuilder issueRefund() {
        return new IssueRefundRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The shipping_fulfillment property
     * @return a {@link ShippingFulfillmentRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ShippingFulfillmentRequestBuilder shippingFulfillment() {
        return new ShippingFulfillmentRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link OrderItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OrderItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/order/{order%2Did}{?fieldGroups*}", pathParameters);
    }
    /**
     * Instantiates a new {@link OrderItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OrderItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/order/{order%2Did}{?fieldGroups*}", rawUrl);
    }
    /**
     * Use this method to retrieve the contents of an order based on its unique identifier, &lt;i&gt;orderId&lt;/i&gt;. This value is returned in the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders&quot; target=&quot;_blank&quot;&gt;getOrders&lt;/a&gt; method&apos;s &lt;strong&gt;orders.orderId&lt;/strong&gt; field when you search for orders by creation date, modification date, or fulfillment status. Include the optional &lt;strong&gt;fieldGroups&lt;/strong&gt; query parameter set to &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt; to return a breakdown of the taxes and fees. &lt;br&gt;&lt;br&gt; The returned &lt;strong&gt;Order&lt;/strong&gt; object contains information you can use to create and process fulfillments, including the following: &lt;ul&gt; &lt;li&gt;Information about the buyer and seller&lt;/li&gt; &lt;li&gt;Information about the order&apos;s line items&lt;/li&gt; &lt;li&gt; The plans for packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;The status of payment, packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;A summary of monetary amounts specific to the order such as pricing, payments, and shipping costs&lt;/li&gt; &lt;li&gt;A summary of applied taxes and fees and, optionally, a breakdown of each &lt;/li&gt;&lt;/ul&gt;
     * @return a {@link Order}
     * @throws ErrorResponse When receiving a 400 status code
     * @throws ErrorResponse When receiving a 404 status code
     * @throws ErrorResponse When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public Order get() {
        return get(null);
    }
    /**
     * Use this method to retrieve the contents of an order based on its unique identifier, &lt;i&gt;orderId&lt;/i&gt;. This value is returned in the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders&quot; target=&quot;_blank&quot;&gt;getOrders&lt;/a&gt; method&apos;s &lt;strong&gt;orders.orderId&lt;/strong&gt; field when you search for orders by creation date, modification date, or fulfillment status. Include the optional &lt;strong&gt;fieldGroups&lt;/strong&gt; query parameter set to &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt; to return a breakdown of the taxes and fees. &lt;br&gt;&lt;br&gt; The returned &lt;strong&gt;Order&lt;/strong&gt; object contains information you can use to create and process fulfillments, including the following: &lt;ul&gt; &lt;li&gt;Information about the buyer and seller&lt;/li&gt; &lt;li&gt;Information about the order&apos;s line items&lt;/li&gt; &lt;li&gt; The plans for packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;The status of payment, packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;A summary of monetary amounts specific to the order such as pricing, payments, and shipping costs&lt;/li&gt; &lt;li&gt;A summary of applied taxes and fees and, optionally, a breakdown of each &lt;/li&gt;&lt;/ul&gt;
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Order}
     * @throws ErrorResponse When receiving a 400 status code
     * @throws ErrorResponse When receiving a 404 status code
     * @throws ErrorResponse When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public Order get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponse::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponse::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponse::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, Order::createFromDiscriminatorValue);
    }
    /**
     * Use this method to retrieve the contents of an order based on its unique identifier, &lt;i&gt;orderId&lt;/i&gt;. This value is returned in the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders&quot; target=&quot;_blank&quot;&gt;getOrders&lt;/a&gt; method&apos;s &lt;strong&gt;orders.orderId&lt;/strong&gt; field when you search for orders by creation date, modification date, or fulfillment status. Include the optional &lt;strong&gt;fieldGroups&lt;/strong&gt; query parameter set to &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt; to return a breakdown of the taxes and fees. &lt;br&gt;&lt;br&gt; The returned &lt;strong&gt;Order&lt;/strong&gt; object contains information you can use to create and process fulfillments, including the following: &lt;ul&gt; &lt;li&gt;Information about the buyer and seller&lt;/li&gt; &lt;li&gt;Information about the order&apos;s line items&lt;/li&gt; &lt;li&gt; The plans for packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;The status of payment, packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;A summary of monetary amounts specific to the order such as pricing, payments, and shipping costs&lt;/li&gt; &lt;li&gt;A summary of applied taxes and fees and, optionally, a breakdown of each &lt;/li&gt;&lt;/ul&gt;
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Use this method to retrieve the contents of an order based on its unique identifier, &lt;i&gt;orderId&lt;/i&gt;. This value is returned in the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders&quot; target=&quot;_blank&quot;&gt;getOrders&lt;/a&gt; method&apos;s &lt;strong&gt;orders.orderId&lt;/strong&gt; field when you search for orders by creation date, modification date, or fulfillment status. Include the optional &lt;strong&gt;fieldGroups&lt;/strong&gt; query parameter set to &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt; to return a breakdown of the taxes and fees. &lt;br&gt;&lt;br&gt; The returned &lt;strong&gt;Order&lt;/strong&gt; object contains information you can use to create and process fulfillments, including the following: &lt;ul&gt; &lt;li&gt;Information about the buyer and seller&lt;/li&gt; &lt;li&gt;Information about the order&apos;s line items&lt;/li&gt; &lt;li&gt; The plans for packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;The status of payment, packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;A summary of monetary amounts specific to the order such as pricing, payments, and shipping costs&lt;/li&gt; &lt;li&gt;A summary of applied taxes and fees and, optionally, a breakdown of each &lt;/li&gt;&lt;/ul&gt;
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link OrderItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrderItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new OrderItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Use this method to retrieve the contents of an order based on its unique identifier, &lt;i&gt;orderId&lt;/i&gt;. This value is returned in the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders&quot; target=&quot;_blank&quot;&gt;getOrders&lt;/a&gt; method&apos;s &lt;strong&gt;orders.orderId&lt;/strong&gt; field when you search for orders by creation date, modification date, or fulfillment status. Include the optional &lt;strong&gt;fieldGroups&lt;/strong&gt; query parameter set to &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt; to return a breakdown of the taxes and fees. &lt;br&gt;&lt;br&gt; The returned &lt;strong&gt;Order&lt;/strong&gt; object contains information you can use to create and process fulfillments, including the following: &lt;ul&gt; &lt;li&gt;Information about the buyer and seller&lt;/li&gt; &lt;li&gt;Information about the order&apos;s line items&lt;/li&gt; &lt;li&gt; The plans for packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;The status of payment, packaging, addressing, and shipping the order&lt;/li&gt; &lt;li&gt;A summary of monetary amounts specific to the order such as pricing, payments, and shipping costs&lt;/li&gt; &lt;li&gt;A summary of applied taxes and fees and, optionally, a breakdown of each &lt;/li&gt;&lt;/ul&gt;
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * This parameter lets you control what is returned in the response.&lt;br&gt;&lt;br&gt;&lt;span class=&quot;tablenote&quot;&gt;&lt;strong&gt;Note:&lt;/strong&gt; The only presently supported value is &lt;code&gt;TAX_BREAKDOWN&lt;/code&gt;. This field group adds additional fields to the response that return a breakdown of taxes and fees.&lt;/span&gt;
         */
        @jakarta.annotation.Nullable
        public GetFieldGroupsQueryParameterType fieldGroups;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("fieldGroups", fieldGroups);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
}
