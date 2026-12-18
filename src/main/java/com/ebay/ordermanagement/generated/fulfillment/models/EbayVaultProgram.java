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

package com.ebay.ordermanagement.generated.fulfillment.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * This type contains details on the PSA Vault (formerly called eBay Vault) fulfillment type.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EbayVaultProgram implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * This field specifies how a PSA Vault order will be fulfilled. See the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders.ebayvaultfulfillmenttypeenum&quot; target=&quot;_blank &quot;&gt;EbayVaultFulfillmentTypeEnum&lt;/a&gt; type for the descriptions of each of the fulfillment types.
     */
    private EbayVaultFulfillmentTypeEnum fulfillmentType;
    /**
     * Instantiates a new {@link EbayVaultProgram} and sets the default values.
     */
    public EbayVaultProgram() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EbayVaultProgram}
     */
    @jakarta.annotation.Nonnull
    public static EbayVaultProgram createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EbayVaultProgram();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("fulfillmentType", (n) -> { this.setFulfillmentType(n.getEnumValue(EbayVaultFulfillmentTypeEnum::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fulfillmentType property value. This field specifies how a PSA Vault order will be fulfilled. See the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders.ebayvaultfulfillmenttypeenum&quot; target=&quot;_blank &quot;&gt;EbayVaultFulfillmentTypeEnum&lt;/a&gt; type for the descriptions of each of the fulfillment types.
     * @return a {@link EbayVaultFulfillmentTypeEnum}
     */
    @jakarta.annotation.Nullable
    public EbayVaultFulfillmentTypeEnum getFulfillmentType() {
        return this.fulfillmentType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("fulfillmentType", this.getFulfillmentType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the fulfillmentType property value. This field specifies how a PSA Vault order will be fulfilled. See the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders.ebayvaultfulfillmenttypeenum&quot; target=&quot;_blank &quot;&gt;EbayVaultFulfillmentTypeEnum&lt;/a&gt; type for the descriptions of each of the fulfillment types.
     * @param value Value to set for the fulfillmentType property.
     */
    public void setFulfillmentType(@jakarta.annotation.Nullable final EbayVaultFulfillmentTypeEnum value) {
        this.fulfillmentType = value;
    }
}
