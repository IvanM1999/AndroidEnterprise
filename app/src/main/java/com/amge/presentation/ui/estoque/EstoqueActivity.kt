package com.amge.presentation.ui.estoque

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amge.data.local.database.AppDatabase
import com.amge.data.repository.EstoqueRepositoryImpl
import com.amge.domain.usecase.BuscarPorCodigoUseCase
import com.amge.domain.usecase.BuscarPorNomeUseCase
import com.amge.domain.usecase.CalcularTotalEstoqueUseCase
import com.amge.domain.usecase.DeletarItemUseCase
import com.amge.domain.usecase.ObterQuantidadeItensUseCase
import com.amge.domain.usecase.ObterTodosItensUseCase
import com.amge.domain.usecase.SalvarItemUseCase
import com.amge.presentation.ui.login.LoginActivity
import com.amge.presentation.viewmodel.EstadoOperacao
import com.amge.presentation.viewmodel.EstoqueViewModel
import com.amge.security.SessionManager
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Activity principal para visualização e gerenciamento do estoque.
 * Exibe lista de itens, busca, e valor total do estoque.
 */
class EstoqueActivity : AppCompatActivity() {
    
    private lateinit var viewModel: EstoqueViewModel
    private lateinit var adapter: ItemEstoqueAdapter
    
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: CircularProgressIndicator
    private lateinit var searchNomeInput: TextInputEditText
    private lateinit var searchCodigoInput: TextInputEditText
    private lateinit var btnAdicionarItem: MaterialButton
    private lateinit var btnLogout: MaterialButton
    private lateinit var tvTotalEstoque: android.widget.TextView
    private lateinit var tvQuantidadeItens: android.widget.TextView
    private lateinit var tvErroMensagem: android.widget.TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_estoque)
        
        inicializarViews()
        configurarViewModel()
        configurarRecyclerView()
        configurarListeners()
        observarDados()
    }
    
    private fun inicializarViews() {
        recyclerView = findViewById(R.id.recycler_itens)
        progressBar = findViewById(R.id.progress_bar)
        searchNomeInput = findViewById(R.id.search_nome_input)
        searchCodigoInput = findViewById(R.id.search_codigo_input)
        btnAdicionarItem = findViewById(R.id.btn_adicionar_item)
        btnLogout = findViewById(R.id.btn_logout)
        tvTotalEstoque = findViewById(R.id.tv_total_estoque)
        tvQuantidadeItens = findViewById(R.id.tv_quantidade_itens)
        tvErroMensagem = findViewById(R.id.tv_erro_mensagem)
    }
    
    private fun configurarViewModel() {
        // Inicializa o banco de dados e repositório
        val db = AppDatabase.getInstance(this)
        val repository = EstoqueRepositoryImpl(db.itemEstoqueDAO())
        
        // Cria os UseCases
        val obterTodosItensUseCase = ObterTodosItensUseCase(repository)
        val buscarPorNomeUseCase = BuscarPorNomeUseCase(repository)
        val buscarPorCodigoUseCase = BuscarPorCodigoUseCase(repository)
        val calcularTotalEstoqueUseCase = CalcularTotalEstoqueUseCase(repository)
        val salvarItemUseCase = SalvarItemUseCase(repository)
        val deletarItemUseCase = DeletarItemUseCase(repository)
        val obterQuantidadeItensUseCase = ObterQuantidadeItensUseCase(repository)
        
        // Cria o ViewModel
        viewModel = ViewModelProvider(this, EstoqueViewModelFactory(
            obterTodosItensUseCase,
            buscarPorNomeUseCase,
            buscarPorCodigoUseCase,
            calcularTotalEstoqueUseCase,
            salvarItemUseCase,
            deletarItemUseCase,
            obterQuantidadeItensUseCase
        )).get(EstoqueViewModel::class.java)
    }
    
    private fun configurarRecyclerView() {
        adapter = ItemEstoqueAdapter(
            onDeleteClick = { item ->
                viewModel.deletarItem(item)
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
    
    private fun configurarListeners() {
        btnAdicionarItem.setOnClickListener {
            // TODO: Abrir Activity de formulário
            Toast.makeText(this, "Formulário de item em desenvolvimento", Toast.LENGTH_SHORT).show()
        }
        
        btnLogout.setOnClickListener {
            realizarLogout()
        }
        
        searchNomeInput.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.toString()?.isNotBlank() == true) {
                    viewModel.buscarPorNome(s.toString())
                } else {
                    viewModel.cancelarBusca()
                }
            }
            
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }
    
    private fun observarDados() {
        viewModel.itens.observe(this) { itens ->
            adapter.submitList(itens)
        }
        
        viewModel.totalEstoque.observe(this) { total ->
            tvTotalEstoque.text = String.format("R$ %.2f", total)
        }
        
        viewModel.quantidadeItens.observe(this) { quantidade ->
            tvQuantidadeItens.text = "Total: $quantidade itens"
        }
        
        viewModel.estadoOperacao.observe(this) { estado ->
            when (estado) {
                is EstadoOperacao.Carregando -> {
                    progressBar.visibility = View.VISIBLE
                    tvErroMensagem.visibility = View.GONE
                }
                is EstadoOperacao.Sucesso -> {
                    progressBar.visibility = View.GONE
                    tvErroMensagem.visibility = View.GONE
                }
                is EstadoOperacao.Erro -> {
                    progressBar.visibility = View.GONE
                    tvErroMensagem.visibility = View.VISIBLE
                    tvErroMensagem.text = estado.mensagem
                }
                else -> {}
            }
        }
    }
    
    private fun realizarLogout() {
        val sessionManager = SessionManager(this)
        sessionManager.limparToken()
        
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
    
    /**
     * Factory para criar instância do EstoqueViewModel.
     */
    private class EstoqueViewModelFactory(
        private val obterTodosItensUseCase: ObterTodosItensUseCase,
        private val buscarPorNomeUseCase: BuscarPorNomeUseCase,
        private val buscarPorCodigoUseCase: BuscarPorCodigoUseCase,
        private val calcularTotalEstoqueUseCase: CalcularTotalEstoqueUseCase,
        private val salvarItemUseCase: SalvarItemUseCase,
        private val deletarItemUseCase: DeletarItemUseCase,
        private val obterQuantidadeItensUseCase: ObterQuantidadeItensUseCase
    ) : ViewModelProvider.Factory {
        
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return EstoqueViewModel(
                obterTodosItensUseCase,
                buscarPorNomeUseCase,
                buscarPorCodigoUseCase,
                calcularTotalEstoqueUseCase,
                salvarItemUseCase,
                deletarItemUseCase,
                obterQuantidadeItensUseCase
            ) as T
        }
    }
}
