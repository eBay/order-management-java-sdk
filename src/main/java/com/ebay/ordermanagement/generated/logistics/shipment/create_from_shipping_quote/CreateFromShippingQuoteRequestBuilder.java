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

package com.ebay.ordermanagement.generated.logistics.shipment.create_from_shipping_quote;

import com.ebay.ordermanagement.generated.logistics.models.CreateShipmentFromQuoteRequest;
import com.ebay.ordermanagement.generated.logistics.models.Error;
import com.ebay.ordermanagement.generated.logistics.models.Shipment;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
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
 * Builds and executes requests for operations under /shipment/create_from_shipping_quote
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateFromShippingQuoteRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link CreateFromShippingQuoteRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CreateFromShippingQuoteRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/shipment/create_from_shipping_quote", pathParameters);
    }
    /**
     * Instantiates a new {@link CreateFromShippingQuoteRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CreateFromShippingQuoteRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/shipment/create_from_shipping_quote", rawUrl);
    }
    /**
     * This method creates a shipment based on the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; and &lt;strong&gt;rateId&lt;/strong&gt; values supplied in the request. The rate identified by the &lt;strong&gt;rateId&lt;/strong&gt; value specifies the carrier and service for the package shipment, and the rate ID must be contained in the shipping quote identified by the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; value. Call &lt;strong&gt;createShippingQuote&lt;/strong&gt; to retrieve a set of live shipping rates.&lt;br&gt;&lt;br&gt;&lt;span class=&quot;tablenote&quot;&gt;&lt;strong&gt;Note:&lt;/strong&gt; The Logistics API only supports USPS shipping rates and labels.&lt;/span&gt;&lt;br/&gt;When you create a shipment, eBay generates a shipping label that you can download and use to ship your package.&lt;br/&gt;&lt;br/&gt;In a &lt;strong&gt;createFromShippingQuote&lt;/strong&gt; request, sellers can include a list of shipping options they want to add to the base service quoted in the selected rate. The list of available shipping options is specific to each quoted rate and if available, the options are listed in the rate container of the shipping quote.&lt;br/&gt;&lt;br/&gt;In addition to a configurable return-to location and other details about the shipment, the response to this method includes:&lt;ul&gt;&lt;li&gt;The shipping carrier and service to be used for the package shipment&lt;/li&gt;&lt;li&gt;A list of selected shipping options, if any&lt;/li&gt;&lt;li&gt;The shipment tracking number&lt;/li&gt;&lt;li&gt;The total shipping cost (the sum cost of the base shipping service and any added options)&lt;/li&gt;&lt;/ul&gt;When you create a shipment, your billing agreement account is charged the sum of the &lt;strong&gt;baseShippingCost&lt;/strong&gt; and the total cost of any additional shipping options you might have selected. Use the URL returned in the &lt;strong&gt;labelDownloadUrl&lt;/strong&gt; field, or call &lt;strong&gt;downloadLabelFile&lt;/strong&gt; with the &lt;strong&gt;shipmentId&lt;/strong&gt; value from the response, to download a shipping label for your package.&lt;br/&gt;&lt;br/&gt;&lt;div class=&quot;msgbox_important&quot;&gt;&lt;p class=&quot;msgbox_importantInDiv&quot; data-mc-autonum=&quot;&amp;lt;b&amp;gt;&amp;lt;span style=&amp;quot;color: #dd1e31;&amp;quot; class=&amp;quot;mcFormatColor&amp;quot;&amp;gt;Important! &amp;lt;/span&amp;gt;&amp;lt;/b&amp;gt;&quot;&gt;&lt;span class=&quot;autonumber&quot;&gt;&lt;span&gt;&lt;strong&gt;&lt;span style=&quot;color: #dd1e31;&quot; class=&quot;mcFormatColor&quot;&gt;Important!&lt;/span&gt;&lt;/strong&gt;&lt;/span&gt;&lt;/span&gt; Sellers must set up their payment method before they can use this method to create a shipment and the associated shipping label.&lt;/p&gt;&lt;/div&gt;&lt;h5 id=&quot;ba&quot;&gt;Set up a billing agreement&lt;/h5&gt;Prior to using this method to create a shipment, sellers must first set up their billing agreement. Failure to do so will return &lt;code&gt;Error 90030 Payment could not be completed.&lt;/code&gt;&lt;br/&gt;&lt;br/&gt;The preferred method for sellers to set up their billing agreement is to go to &lt;a href=&quot;https://www.ebay.com/ship/bulk/payments &quot; target=&quot;_blank&quot;&gt;Set up billing agreement&lt;/a&gt; and follow the on-screen directions.&lt;br/&gt;&lt;br/&gt;Alternatively, sellers can do the following:&lt;ul&gt;&lt;li&gt;Go to https://www.ebay.com/ship/single/{order_id}, where {order_id} is that of the order for which the label is being printed.&lt;/li&gt;&lt;li&gt;When prompted, select &lt;strong&gt;PayPal&lt;/strong&gt;.&lt;/li&gt;&lt;li&gt;Verify that &lt;strong&gt;Save PayPal for future purchases&lt;/strong&gt; is selected.&lt;/li&gt;&lt;li&gt;Click &lt;strong&gt;Set up Payments&lt;/strong&gt; which will open PayPal in a pop-up window.&lt;/li&gt;&lt;li&gt;Log in using &lt;i&gt;PayPal credentials&lt;/i&gt;, and then follow the on-screen prompts to set up the billing agreement.&lt;/li&gt;&lt;li&gt;Once the agreement has been set up, sellers can leave this page as there is no need to actually print a label.&lt;/li&gt;&lt;/ul&gt;
     * @param body The create shipment from quote request.
     * @return a {@link Shipment}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 409 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public Shipment post(@jakarta.annotation.Nonnull final CreateShipmentFromQuoteRequest body) {
        return post(body, null);
    }
    /**
     * This method creates a shipment based on the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; and &lt;strong&gt;rateId&lt;/strong&gt; values supplied in the request. The rate identified by the &lt;strong&gt;rateId&lt;/strong&gt; value specifies the carrier and service for the package shipment, and the rate ID must be contained in the shipping quote identified by the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; value. Call &lt;strong&gt;createShippingQuote&lt;/strong&gt; to retrieve a set of live shipping rates.&lt;br&gt;&lt;br&gt;&lt;span class=&quot;tablenote&quot;&gt;&lt;strong&gt;Note:&lt;/strong&gt; The Logistics API only supports USPS shipping rates and labels.&lt;/span&gt;&lt;br/&gt;When you create a shipment, eBay generates a shipping label that you can download and use to ship your package.&lt;br/&gt;&lt;br/&gt;In a &lt;strong&gt;createFromShippingQuote&lt;/strong&gt; request, sellers can include a list of shipping options they want to add to the base service quoted in the selected rate. The list of available shipping options is specific to each quoted rate and if available, the options are listed in the rate container of the shipping quote.&lt;br/&gt;&lt;br/&gt;In addition to a configurable return-to location and other details about the shipment, the response to this method includes:&lt;ul&gt;&lt;li&gt;The shipping carrier and service to be used for the package shipment&lt;/li&gt;&lt;li&gt;A list of selected shipping options, if any&lt;/li&gt;&lt;li&gt;The shipment tracking number&lt;/li&gt;&lt;li&gt;The total shipping cost (the sum cost of the base shipping service and any added options)&lt;/li&gt;&lt;/ul&gt;When you create a shipment, your billing agreement account is charged the sum of the &lt;strong&gt;baseShippingCost&lt;/strong&gt; and the total cost of any additional shipping options you might have selected. Use the URL returned in the &lt;strong&gt;labelDownloadUrl&lt;/strong&gt; field, or call &lt;strong&gt;downloadLabelFile&lt;/strong&gt; with the &lt;strong&gt;shipmentId&lt;/strong&gt; value from the response, to download a shipping label for your package.&lt;br/&gt;&lt;br/&gt;&lt;div class=&quot;msgbox_important&quot;&gt;&lt;p class=&quot;msgbox_importantInDiv&quot; data-mc-autonum=&quot;&amp;lt;b&amp;gt;&amp;lt;span style=&amp;quot;color: #dd1e31;&amp;quot; class=&amp;quot;mcFormatColor&amp;quot;&amp;gt;Important! &amp;lt;/span&amp;gt;&amp;lt;/b&amp;gt;&quot;&gt;&lt;span class=&quot;autonumber&quot;&gt;&lt;span&gt;&lt;strong&gt;&lt;span style=&quot;color: #dd1e31;&quot; class=&quot;mcFormatColor&quot;&gt;Important!&lt;/span&gt;&lt;/strong&gt;&lt;/span&gt;&lt;/span&gt; Sellers must set up their payment method before they can use this method to create a shipment and the associated shipping label.&lt;/p&gt;&lt;/div&gt;&lt;h5 id=&quot;ba&quot;&gt;Set up a billing agreement&lt;/h5&gt;Prior to using this method to create a shipment, sellers must first set up their billing agreement. Failure to do so will return &lt;code&gt;Error 90030 Payment could not be completed.&lt;/code&gt;&lt;br/&gt;&lt;br/&gt;The preferred method for sellers to set up their billing agreement is to go to &lt;a href=&quot;https://www.ebay.com/ship/bulk/payments &quot; target=&quot;_blank&quot;&gt;Set up billing agreement&lt;/a&gt; and follow the on-screen directions.&lt;br/&gt;&lt;br/&gt;Alternatively, sellers can do the following:&lt;ul&gt;&lt;li&gt;Go to https://www.ebay.com/ship/single/{order_id}, where {order_id} is that of the order for which the label is being printed.&lt;/li&gt;&lt;li&gt;When prompted, select &lt;strong&gt;PayPal&lt;/strong&gt;.&lt;/li&gt;&lt;li&gt;Verify that &lt;strong&gt;Save PayPal for future purchases&lt;/strong&gt; is selected.&lt;/li&gt;&lt;li&gt;Click &lt;strong&gt;Set up Payments&lt;/strong&gt; which will open PayPal in a pop-up window.&lt;/li&gt;&lt;li&gt;Log in using &lt;i&gt;PayPal credentials&lt;/i&gt;, and then follow the on-screen prompts to set up the billing agreement.&lt;/li&gt;&lt;li&gt;Once the agreement has been set up, sellers can leave this page as there is no need to actually print a label.&lt;/li&gt;&lt;/ul&gt;
     * @param body The create shipment from quote request.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Shipment}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 409 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public Shipment post(@jakarta.annotation.Nonnull final CreateShipmentFromQuoteRequest body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("409", Error::createFromDiscriminatorValue);
        errorMapping.put("500", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, Shipment::createFromDiscriminatorValue);
    }
    /**
     * This method creates a shipment based on the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; and &lt;strong&gt;rateId&lt;/strong&gt; values supplied in the request. The rate identified by the &lt;strong&gt;rateId&lt;/strong&gt; value specifies the carrier and service for the package shipment, and the rate ID must be contained in the shipping quote identified by the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; value. Call &lt;strong&gt;createShippingQuote&lt;/strong&gt; to retrieve a set of live shipping rates.&lt;br&gt;&lt;br&gt;&lt;span class=&quot;tablenote&quot;&gt;&lt;strong&gt;Note:&lt;/strong&gt; The Logistics API only supports USPS shipping rates and labels.&lt;/span&gt;&lt;br/&gt;When you create a shipment, eBay generates a shipping label that you can download and use to ship your package.&lt;br/&gt;&lt;br/&gt;In a &lt;strong&gt;createFromShippingQuote&lt;/strong&gt; request, sellers can include a list of shipping options they want to add to the base service quoted in the selected rate. The list of available shipping options is specific to each quoted rate and if available, the options are listed in the rate container of the shipping quote.&lt;br/&gt;&lt;br/&gt;In addition to a configurable return-to location and other details about the shipment, the response to this method includes:&lt;ul&gt;&lt;li&gt;The shipping carrier and service to be used for the package shipment&lt;/li&gt;&lt;li&gt;A list of selected shipping options, if any&lt;/li&gt;&lt;li&gt;The shipment tracking number&lt;/li&gt;&lt;li&gt;The total shipping cost (the sum cost of the base shipping service and any added options)&lt;/li&gt;&lt;/ul&gt;When you create a shipment, your billing agreement account is charged the sum of the &lt;strong&gt;baseShippingCost&lt;/strong&gt; and the total cost of any additional shipping options you might have selected. Use the URL returned in the &lt;strong&gt;labelDownloadUrl&lt;/strong&gt; field, or call &lt;strong&gt;downloadLabelFile&lt;/strong&gt; with the &lt;strong&gt;shipmentId&lt;/strong&gt; value from the response, to download a shipping label for your package.&lt;br/&gt;&lt;br/&gt;&lt;div class=&quot;msgbox_important&quot;&gt;&lt;p class=&quot;msgbox_importantInDiv&quot; data-mc-autonum=&quot;&amp;lt;b&amp;gt;&amp;lt;span style=&amp;quot;color: #dd1e31;&amp;quot; class=&amp;quot;mcFormatColor&amp;quot;&amp;gt;Important! &amp;lt;/span&amp;gt;&amp;lt;/b&amp;gt;&quot;&gt;&lt;span class=&quot;autonumber&quot;&gt;&lt;span&gt;&lt;strong&gt;&lt;span style=&quot;color: #dd1e31;&quot; class=&quot;mcFormatColor&quot;&gt;Important!&lt;/span&gt;&lt;/strong&gt;&lt;/span&gt;&lt;/span&gt; Sellers must set up their payment method before they can use this method to create a shipment and the associated shipping label.&lt;/p&gt;&lt;/div&gt;&lt;h5 id=&quot;ba&quot;&gt;Set up a billing agreement&lt;/h5&gt;Prior to using this method to create a shipment, sellers must first set up their billing agreement. Failure to do so will return &lt;code&gt;Error 90030 Payment could not be completed.&lt;/code&gt;&lt;br/&gt;&lt;br/&gt;The preferred method for sellers to set up their billing agreement is to go to &lt;a href=&quot;https://www.ebay.com/ship/bulk/payments &quot; target=&quot;_blank&quot;&gt;Set up billing agreement&lt;/a&gt; and follow the on-screen directions.&lt;br/&gt;&lt;br/&gt;Alternatively, sellers can do the following:&lt;ul&gt;&lt;li&gt;Go to https://www.ebay.com/ship/single/{order_id}, where {order_id} is that of the order for which the label is being printed.&lt;/li&gt;&lt;li&gt;When prompted, select &lt;strong&gt;PayPal&lt;/strong&gt;.&lt;/li&gt;&lt;li&gt;Verify that &lt;strong&gt;Save PayPal for future purchases&lt;/strong&gt; is selected.&lt;/li&gt;&lt;li&gt;Click &lt;strong&gt;Set up Payments&lt;/strong&gt; which will open PayPal in a pop-up window.&lt;/li&gt;&lt;li&gt;Log in using &lt;i&gt;PayPal credentials&lt;/i&gt;, and then follow the on-screen prompts to set up the billing agreement.&lt;/li&gt;&lt;li&gt;Once the agreement has been set up, sellers can leave this page as there is no need to actually print a label.&lt;/li&gt;&lt;/ul&gt;
     * @param body The create shipment from quote request.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateShipmentFromQuoteRequest body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * This method creates a shipment based on the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; and &lt;strong&gt;rateId&lt;/strong&gt; values supplied in the request. The rate identified by the &lt;strong&gt;rateId&lt;/strong&gt; value specifies the carrier and service for the package shipment, and the rate ID must be contained in the shipping quote identified by the &lt;strong&gt;shippingQuoteId&lt;/strong&gt; value. Call &lt;strong&gt;createShippingQuote&lt;/strong&gt; to retrieve a set of live shipping rates.&lt;br&gt;&lt;br&gt;&lt;span class=&quot;tablenote&quot;&gt;&lt;strong&gt;Note:&lt;/strong&gt; The Logistics API only supports USPS shipping rates and labels.&lt;/span&gt;&lt;br/&gt;When you create a shipment, eBay generates a shipping label that you can download and use to ship your package.&lt;br/&gt;&lt;br/&gt;In a &lt;strong&gt;createFromShippingQuote&lt;/strong&gt; request, sellers can include a list of shipping options they want to add to the base service quoted in the selected rate. The list of available shipping options is specific to each quoted rate and if available, the options are listed in the rate container of the shipping quote.&lt;br/&gt;&lt;br/&gt;In addition to a configurable return-to location and other details about the shipment, the response to this method includes:&lt;ul&gt;&lt;li&gt;The shipping carrier and service to be used for the package shipment&lt;/li&gt;&lt;li&gt;A list of selected shipping options, if any&lt;/li&gt;&lt;li&gt;The shipment tracking number&lt;/li&gt;&lt;li&gt;The total shipping cost (the sum cost of the base shipping service and any added options)&lt;/li&gt;&lt;/ul&gt;When you create a shipment, your billing agreement account is charged the sum of the &lt;strong&gt;baseShippingCost&lt;/strong&gt; and the total cost of any additional shipping options you might have selected. Use the URL returned in the &lt;strong&gt;labelDownloadUrl&lt;/strong&gt; field, or call &lt;strong&gt;downloadLabelFile&lt;/strong&gt; with the &lt;strong&gt;shipmentId&lt;/strong&gt; value from the response, to download a shipping label for your package.&lt;br/&gt;&lt;br/&gt;&lt;div class=&quot;msgbox_important&quot;&gt;&lt;p class=&quot;msgbox_importantInDiv&quot; data-mc-autonum=&quot;&amp;lt;b&amp;gt;&amp;lt;span style=&amp;quot;color: #dd1e31;&amp;quot; class=&amp;quot;mcFormatColor&amp;quot;&amp;gt;Important! &amp;lt;/span&amp;gt;&amp;lt;/b&amp;gt;&quot;&gt;&lt;span class=&quot;autonumber&quot;&gt;&lt;span&gt;&lt;strong&gt;&lt;span style=&quot;color: #dd1e31;&quot; class=&quot;mcFormatColor&quot;&gt;Important!&lt;/span&gt;&lt;/strong&gt;&lt;/span&gt;&lt;/span&gt; Sellers must set up their payment method before they can use this method to create a shipment and the associated shipping label.&lt;/p&gt;&lt;/div&gt;&lt;h5 id=&quot;ba&quot;&gt;Set up a billing agreement&lt;/h5&gt;Prior to using this method to create a shipment, sellers must first set up their billing agreement. Failure to do so will return &lt;code&gt;Error 90030 Payment could not be completed.&lt;/code&gt;&lt;br/&gt;&lt;br/&gt;The preferred method for sellers to set up their billing agreement is to go to &lt;a href=&quot;https://www.ebay.com/ship/bulk/payments &quot; target=&quot;_blank&quot;&gt;Set up billing agreement&lt;/a&gt; and follow the on-screen directions.&lt;br/&gt;&lt;br/&gt;Alternatively, sellers can do the following:&lt;ul&gt;&lt;li&gt;Go to https://www.ebay.com/ship/single/{order_id}, where {order_id} is that of the order for which the label is being printed.&lt;/li&gt;&lt;li&gt;When prompted, select &lt;strong&gt;PayPal&lt;/strong&gt;.&lt;/li&gt;&lt;li&gt;Verify that &lt;strong&gt;Save PayPal for future purchases&lt;/strong&gt; is selected.&lt;/li&gt;&lt;li&gt;Click &lt;strong&gt;Set up Payments&lt;/strong&gt; which will open PayPal in a pop-up window.&lt;/li&gt;&lt;li&gt;Log in using &lt;i&gt;PayPal credentials&lt;/i&gt;, and then follow the on-screen prompts to set up the billing agreement.&lt;/li&gt;&lt;li&gt;Once the agreement has been set up, sellers can leave this page as there is no need to actually print a label.&lt;/li&gt;&lt;/ul&gt;
     * @param body The create shipment from quote request.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateShipmentFromQuoteRequest body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CreateFromShippingQuoteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CreateFromShippingQuoteRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CreateFromShippingQuoteRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
