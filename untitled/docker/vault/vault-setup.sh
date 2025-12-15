#!/bin/bash

export VAULT_ADDR=http://localhost:8200
export VAULT_TOKEN=myroot

# Create billing service secrets
vault kv put secret/billing-service \
  database.password=prod-db-password \
  api.key=prod-api-key-xyz \
  jwt.secret=prod-jwt-secret-abc

# Create application-wide secrets
vault kv put secret/application \
  encryption.key=global-encryption-key \
  oauth.client-secret=oauth-secret

echo "Vault secrets configured successfully!"