/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.chemistry.opencmis.commons.impl;

import java.math.BigInteger;

import org.apache.chemistry.opencmis.commons.enums.AclPropagation;
import org.apache.chemistry.opencmis.commons.enums.Action;
import org.apache.chemistry.opencmis.commons.enums.BaseTypeId;
import org.apache.chemistry.opencmis.commons.enums.CapabilityAcl;
import org.apache.chemistry.opencmis.commons.enums.CapabilityChanges;
import org.apache.chemistry.opencmis.commons.enums.CapabilityContentStreamUpdates;
import org.apache.chemistry.opencmis.commons.enums.CapabilityJoin;
import org.apache.chemistry.opencmis.commons.enums.CapabilityOrderBy;
import org.apache.chemistry.opencmis.commons.enums.CapabilityQuery;
import org.apache.chemistry.opencmis.commons.enums.CapabilityRenditions;
import org.apache.chemistry.opencmis.commons.enums.Cardinality;
import org.apache.chemistry.opencmis.commons.enums.ChangeType;
import org.apache.chemistry.opencmis.commons.enums.CmisVersion;
import org.apache.chemistry.opencmis.commons.enums.ContentStreamAllowed;
import org.apache.chemistry.opencmis.commons.enums.DateTimeResolution;
import org.apache.chemistry.opencmis.commons.enums.DecimalPrecision;
import org.apache.chemistry.opencmis.commons.enums.IncludeRelationships;
import org.apache.chemistry.opencmis.commons.enums.PropertyType;
import org.apache.chemistry.opencmis.commons.enums.RelationshipDirection;
import org.apache.chemistry.opencmis.commons.enums.SupportedPermissions;
import org.apache.chemistry.opencmis.commons.enums.UnfileObject;
import org.apache.chemistry.opencmis.commons.enums.Updatability;
import org.apache.chemistry.opencmis.commons.enums.VersioningState;
import org.apache.chemistry.opencmis.commons.exceptions.CmisInvalidArgumentException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisRuntimeException;

/**
 * Helper methods to turn a value into a CMIS enum.
 */
public final class CmisEnumHelper {

    private CmisEnumHelper() {
    }

    @SuppressWarnings("unchecked")
    public static <E extends Enum<?>> E fromValue(final String value, final Class<E> clazz) {
        if (value == null || value.length() == 0) {
            return null;
        }

        try {
            return switch (clazz.getName()) {
                case "org.apache.chemistry.opencmis.commons.enums.Action" ->
                    (E) Action.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.BaseTypeId" ->
                    (E) BaseTypeId.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CmisVersion" ->
                    (E) CmisVersion.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.IncludeRelationships" ->
                    (E) IncludeRelationships.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.impl.ReturnVersion" ->
                    (E) ReturnVersion.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.VersioningState" ->
                    (E) VersioningState.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.RelationshipDirection" ->
                    (E) RelationshipDirection.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.AclPropagation" ->
                    (E) AclPropagation.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.UnfileObject" ->
                    (E) UnfileObject.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.PropertyType" ->
                    (E) PropertyType.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.Cardinality" ->
                    (E) Cardinality.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.Updatability" ->
                    (E) Updatability.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.ContentStreamAllowed" ->
                    (E) ContentStreamAllowed.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.DateTimeResolution" ->
                    (E) DateTimeResolution.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.ChangeType" ->
                    (E) ChangeType.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.SupportedPermissions" ->
                    (E) SupportedPermissions.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityAcl" ->
                    (E) CapabilityAcl.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityChanges" ->
                    (E) CapabilityChanges.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityContentStreamUpdates" ->
                    (E) CapabilityContentStreamUpdates.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityJoin" ->
                    (E) CapabilityJoin.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityOrderBy" ->
                    (E) CapabilityOrderBy.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityQuery" ->
                    (E) CapabilityQuery.fromValue(value);
                case "org.apache.chemistry.opencmis.commons.enums.CapabilityRenditions" ->
                    (E) CapabilityRenditions.fromValue(value);
                default -> throw new CmisRuntimeException(clazz.getSimpleName() + " is not a CMIS enum!");
            };
        } catch (CmisRuntimeException e) {
            throw e;
        } catch (IllegalArgumentException e) {
            throw new CmisInvalidArgumentException("Invalid enum value '" + value + "'!", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static <E extends Enum<?>> E fromValue(final BigInteger value, final Class<E> clazz) {
        if (value == null) {
            return null;
        }

        try {
            return switch (clazz.getName()) {
                case "org.apache.chemistry.opencmis.commons.enums.DecimalPrecision" ->
                    (E) DecimalPrecision.fromValue(value);
                default -> throw new CmisRuntimeException(clazz.getSimpleName() + " is not a CMIS enum!");
            };
        } catch (CmisRuntimeException e) {
            throw e;
        } catch (IllegalArgumentException e) {
            throw new CmisInvalidArgumentException("Invalid enum value '" + value + "'!", e);
        }
    }
}
