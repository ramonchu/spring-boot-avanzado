#!/usr/bin/env bash
# Apartado 20.10.3: Runbooks y automatización
# Runbook: reinicio suave de pedidos-service
# Trigger: alert MemoriaAlta > 90%

SERVICE="pedidos-service"
NAMESPACE="produccion"

echo "Iniciando reinicio suave de $SERVICE"

# 1. Reinicio rolling (sin downtime)
kubectl rollout restart \
  deployment/"$SERVICE" \
  -n "$NAMESPACE"

# 2. Esperar a que todos los pods
#    estén disponibles
kubectl rollout status \
  deployment/"$SERVICE" \
  -n "$NAMESPACE" \
  --timeout=300s || exit 1

# 3. Obtener los pods nuevos, sin los
#    que aún se están cerrando
pods=$(kubectl get pods -n "$NAMESPACE" \
  -l app="$SERVICE" -o json | jq -r \
  '.items[].metadata
   | select(.deletionTimestamp == null)
   | .name')

# 4. Verificar health tras reinicio
for pod in $pods; do
  kubectl exec "$pod" \
    -n "$NAMESPACE" -- \
    curl -s http://localhost:8080/\
actuator/health | \
    jq -e '.status == "UP"' || \
    echo "WARN: $pod no saludable"
done

echo "Reinicio completado"
