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

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * This field specifies how a PSA Vault order will be fulfilled. See the &lt;a href=&quot;/develop/api/sell/fulfillment_api#sell-fulfillment_api-order-getorders.ebayvaultfulfillmenttypeenum&quot; target=&quot;_blank &quot;&gt;EbayVaultFulfillmentTypeEnum&lt;/a&gt; type for the descriptions of each of the fulfillment types.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EbayVaultFulfillmentTypeEnum implements ValuedEnum {
    SELLER_TO_VAULT("SELLER_TO_VAULT"),
    VAULT_TO_VAULT("VAULT_TO_VAULT"),
    VAULT_TO_BUYER("VAULT_TO_BUYER");
    public final String value;
    EbayVaultFulfillmentTypeEnum(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EbayVaultFulfillmentTypeEnum forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "SELLER_TO_VAULT": return SELLER_TO_VAULT;
            case "VAULT_TO_VAULT": return VAULT_TO_VAULT;
            case "VAULT_TO_BUYER": return VAULT_TO_BUYER;
            default: return null;
        }
    }
}
