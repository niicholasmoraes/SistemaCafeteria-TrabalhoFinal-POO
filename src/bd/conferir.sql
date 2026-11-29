-- Consultas de verificacao (sem alterar o banco).
USE cafeteria;
SELECT 'clientes' AS tabela, COUNT(*) AS total FROM cliente
UNION ALL SELECT 'funcionarios',COUNT(*) FROM funcionario
UNION ALL SELECT 'fornecedores',COUNT(*) FROM fornecedor
UNION ALL SELECT 'produtos',COUNT(*) FROM produto
UNION ALL SELECT 'ingredientes',COUNT(*) FROM ingrediente
UNION ALL SELECT 'receitas',COUNT(*) FROM receita
UNION ALL SELECT 'pedidos',COUNT(*) FROM pedido
UNION ALL SELECT 'itens',COUNT(*) FROM item_pedido
UNION ALL SELECT 'vendas',COUNT(*) FROM venda;
SELECT status, COUNT(*) AS quantidade FROM pedido GROUP BY status;
SELECT SUM(i.quantidade*i.preco_unitario) AS faturamento FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo;
SELECT p.nome, SUM(i.quantidade) AS unidades FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo JOIN produto p ON p.codigo=i.produto_codigo GROUP BY p.codigo,p.nome ORDER BY unidades DESC,p.nome;
SELECT p.codigo, p.nome, p.estoque FROM produto p WHERE p.tipo='PRONTO';
SELECT codigo,nome,estoque,unidade FROM ingrediente;
-- Deve retornar zero linhas: vendas sem pedido finalizado e pedidos finalizados sem venda.
SELECT p.codigo,p.status,v.codigo AS venda_codigo FROM pedido p LEFT JOIN venda v ON v.pedido_codigo=p.codigo WHERE (p.status='FINALIZADO' AND v.codigo IS NULL) OR (p.status<>'FINALIZADO' AND v.codigo IS NOT NULL);
