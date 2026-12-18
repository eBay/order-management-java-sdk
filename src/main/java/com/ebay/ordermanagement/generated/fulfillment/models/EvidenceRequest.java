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
 * This type is used by the &lt;strong&gt;evidenceRequests&lt;/strong&gt; array that is returned in the &lt;strong&gt;getPaymentDispute&lt;/strong&gt; response if one or more evidential files are being requested from the seller to help resolve the payment dispute.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EvidenceRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The unique identifier of the evidential file set. This field is only returned if an evidential file set exists for the payment dispute, and now an additional evidence file is being requested to be added to that same evidential file set.
     */
    private String evidenceId;
    /**
     * This enumeration value shows the type of evidential document that is being requested from the seller.
     */
    private EvidenceTypeEnum evidenceType;
    /**
     * This array shows one or more order line items for which the requested evidence file is needed.
     */
    private java.util.List<OrderLineItems> lineItems;
    /**
     * The timestamp in this field shows the date/time when eBay requested the evidential file from the seller in response to a payment dispute. &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     */
    private String requestDate;
    /**
     * The timestamp in this field shows the date/time when the seller is expected to provide the requested evidential file to eBay.  &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     */
    private String respondByDate;
    /**
     * Instantiates a new {@link EvidenceRequest} and sets the default values.
     */
    public EvidenceRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EvidenceRequest}
     */
    @jakarta.annotation.Nonnull
    public static EvidenceRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EvidenceRequest();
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
     * Gets the evidenceId property value. The unique identifier of the evidential file set. This field is only returned if an evidential file set exists for the payment dispute, and now an additional evidence file is being requested to be added to that same evidential file set.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEvidenceId() {
        return this.evidenceId;
    }
    /**
     * Gets the evidenceType property value. This enumeration value shows the type of evidential document that is being requested from the seller.
     * @return a {@link EvidenceTypeEnum}
     */
    @jakarta.annotation.Nullable
    public EvidenceTypeEnum getEvidenceType() {
        return this.evidenceType;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("evidenceId", (n) -> { this.setEvidenceId(n.getStringValue()); });
        deserializerMap.put("evidenceType", (n) -> { this.setEvidenceType(n.getEnumValue(EvidenceTypeEnum::forValue)); });
        deserializerMap.put("lineItems", (n) -> { this.setLineItems(n.getCollectionOfObjectValues(OrderLineItems::createFromDiscriminatorValue)); });
        deserializerMap.put("requestDate", (n) -> { this.setRequestDate(n.getStringValue()); });
        deserializerMap.put("respondByDate", (n) -> { this.setRespondByDate(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lineItems property value. This array shows one or more order line items for which the requested evidence file is needed.
     * @return a {@link java.util.List<OrderLineItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrderLineItems> getLineItems() {
        return this.lineItems;
    }
    /**
     * Gets the requestDate property value. The timestamp in this field shows the date/time when eBay requested the evidential file from the seller in response to a payment dispute. &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestDate() {
        return this.requestDate;
    }
    /**
     * Gets the respondByDate property value. The timestamp in this field shows the date/time when the seller is expected to provide the requested evidential file to eBay.  &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRespondByDate() {
        return this.respondByDate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("evidenceId", this.getEvidenceId());
        writer.writeEnumValue("evidenceType", this.getEvidenceType());
        writer.writeCollectionOfObjectValues("lineItems", this.getLineItems());
        writer.writeStringValue("requestDate", this.getRequestDate());
        writer.writeStringValue("respondByDate", this.getRespondByDate());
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
     * Sets the evidenceId property value. The unique identifier of the evidential file set. This field is only returned if an evidential file set exists for the payment dispute, and now an additional evidence file is being requested to be added to that same evidential file set.
     * @param value Value to set for the evidenceId property.
     */
    public void setEvidenceId(@jakarta.annotation.Nullable final String value) {
        this.evidenceId = value;
    }
    /**
     * Sets the evidenceType property value. This enumeration value shows the type of evidential document that is being requested from the seller.
     * @param value Value to set for the evidenceType property.
     */
    public void setEvidenceType(@jakarta.annotation.Nullable final EvidenceTypeEnum value) {
        this.evidenceType = value;
    }
    /**
     * Sets the lineItems property value. This array shows one or more order line items for which the requested evidence file is needed.
     * @param value Value to set for the lineItems property.
     */
    public void setLineItems(@jakarta.annotation.Nullable final java.util.List<OrderLineItems> value) {
        this.lineItems = value;
    }
    /**
     * Sets the requestDate property value. The timestamp in this field shows the date/time when eBay requested the evidential file from the seller in response to a payment dispute. &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     * @param value Value to set for the requestDate property.
     */
    public void setRequestDate(@jakarta.annotation.Nullable final String value) {
        this.requestDate = value;
    }
    /**
     * Sets the respondByDate property value. The timestamp in this field shows the date/time when the seller is expected to provide the requested evidential file to eBay.  &lt;br&gt;&lt;br&gt;The timestamps returned here use the &lt;a href=&quot;https://www.iso.org/iso-8601-date-and-time-format.html&quot; title=&quot;https://www.iso.org &quot; target=&quot;_blank&quot;&gt;ISO&amp;nbsp;8601&lt;/a&gt; 24-hour date and time format, and the time zone used is Universal Coordinated Time (UTC), also known as Greenwich Mean Time (GMT), or Zulu. The ISO 8601 format looks like this: &lt;em&gt;yyyy-MM-ddThh:mm.ss.sssZ&lt;/em&gt;. An example would be &lt;code&gt;2019-08-04T19:09:02.768Z&lt;/code&gt;.
     * @param value Value to set for the respondByDate property.
     */
    public void setRespondByDate(@jakarta.annotation.Nullable final String value) {
        this.respondByDate = value;
    }
}
