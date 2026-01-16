INSERT INTO users (username, email, password, role)
VALUES (
  'usuario',
  'usuario@usuario.com',
  '$2a$12$Jj6xb8k5eOFGfxhrs3cti.nljuSEpNqdo0ntpPMQA0Tcvy5vLmaYG',
  'ROLE_USER'
)
ON CONFLICT (email) DO NOTHING;