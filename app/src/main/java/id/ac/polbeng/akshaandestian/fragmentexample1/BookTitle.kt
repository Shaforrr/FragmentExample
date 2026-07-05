package id.ac.polbeng.akshaandestian.fragmentexample1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.ac.polbeng.akshaandestian.fragmentexample1.databinding.BookTitlesBinding

class BookTitle : Fragment(), View.OnClickListener {

    private var _binding: BookTitlesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = BookTitlesBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.learnAp.setOnClickListener(this)
        binding.learnApWithKotlin.setOnClickListener(this)
        binding.minimumAp.setOnClickListener(this)
    }

    override fun onClick(v: View) {

        var index = 0

        when (v.id) {

            R.id.learn_ap -> index = 0

            R.id.learn_ap_with_kotlin -> index = 1

            R.id.minimum_ap -> index = 2
        }

        val fragment =
            parentFragmentManager.findFragmentById(R.id.fragment_book_description)
                    as BookDescription

        fragment.changeDescription(index)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}